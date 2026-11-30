
package com.aether.browser

import android.app.Activity
import android.os.Bundle
import android.view.Gravity
import android.view.View
import android.view.inputmethod.EditorInfo
import android.graphics.Color
import android.webkit.WebChromeClient
import android.webkit.WebView
import android.webkit.WebViewClient
import android.webkit.WebSettings
import android.widget.*
import android.graphics.drawable.GradientDrawable

class MainActivity : Activity() {

    private lateinit var web: WebView
    private lateinit var address: EditText
    private lateinit var brand: TextView

    private var desktop = false
    private var carMode = false

    private val bg = Color.rgb(16, 16, 24)
    private val panel = Color.rgb(30, 30, 44)

    private fun dp(n: Int) =
        (n * resources.displayMetrics.density).toInt()

    private fun carDp(phoneSize: Int, carSize: Int) =
        dp(if (carMode) carSize else phoneSize)

    private fun shape(c: Int, r: Int) =
        GradientDrawable().apply {
            setColor(c)
            cornerRadius = dp(r).toFloat()
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        carMode = packageManager.hasSystemFeature(
            "android.hardware.type.automotive"
        )

        window.statusBarColor = bg
        window.navigationBarColor = bg

        makeUi()

        if (savedInstanceState == null) {
            web.loadUrl("https://www.google.com")
        } else {
            web.restoreState(savedInstanceState)
        }
    }

    private fun makeUi() {

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(bg)
            setPadding(dp(12), dp(8), dp(12), dp(6))
        }

        val top = LinearLayout(this).apply {
            gravity = Gravity.CENTER_VERTICAL
        }

        val logoView = ImageView(this).apply {
            setImageResource(R.drawable.aether_logo)
            contentDescription = "Aether logo"
            scaleType = ImageView.ScaleType.CENTER_CROP
        }

        top.addView(
            logoView,
            LinearLayout.LayoutParams(
                carDp(42, 64),
                carDp(42, 64)
            )
        )

        brand = TextView(this).apply {
            text = "AETHER"
            textSize = if (carMode) 24f else 20f
            setTextColor(Color.WHITE)
            typeface = android.graphics.Typeface.DEFAULT_BOLD
            letterSpacing = 0.12f
        }

        top.addView(
            brand,
            LinearLayout.LayoutParams(
                0,
                carDp(42, 64),
                1f
            ).apply {
                leftMargin = dp(8)
            }
        )

        top.addView(
            button("⌂").apply {
                setOnClickListener {
                    web.loadUrl("https://www.google.com")
                }
            },
            LinearLayout.LayoutParams(
                carDp(44, 64),
                carDp(42, 64)
            )
        )

        top.addView(
            button("▢").apply {
                setOnClickListener {
                    Toast.makeText(
                        this@MainActivity,
                        "Aether 1.0 · single tab",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            },
            LinearLayout.LayoutParams(
                carDp(44, 64),
                carDp(42, 64)
            )
        )

        root.addView(top)

        val bar = LinearLayout(this).apply {
            gravity = Gravity.CENTER_VERTICAL
            background = shape(panel, 18)
            setPadding(dp(10), 0, dp(4), 0)
        }

        address = EditText(this).apply {
            hint = "Search or enter website"
            setHintTextColor(Color.LTGRAY)
            setTextColor(Color.WHITE)
            textSize = if (carMode) 24f else 14f

            setSingleLine(true)

            setBackgroundColor(Color.TRANSPARENT)

            imeOptions = EditorInfo.IME_ACTION_GO

            inputType =
                android.text.InputType.TYPE_CLASS_TEXT or
                android.text.InputType.TYPE_TEXT_VARIATION_URI

            setOnEditorActionListener { _, actionId, _ ->

                if (
                    actionId == EditorInfo.IME_ACTION_GO ||
                    actionId == EditorInfo.IME_ACTION_DONE
                ) {
                    navigate(address.text.toString())
                    true
                } else {
                    false
                }
            }
        }

        bar.addView(
            address,
            LinearLayout.LayoutParams(
                0,
                carDp(48, 64),
                1f
            )
        )

        bar.addView(
            button("↵").apply {
                setOnClickListener {
                    navigate(address.text.toString())
                }
            },
            LinearLayout.LayoutParams(
                carDp(42, 64),
                carDp(42, 64)
            )
        )

        root.addView(
            bar,
            LinearLayout.LayoutParams(
                -1,
                carDp(50, 64)
            ).apply {
                topMargin = dp(8)
            }
        )

        web = WebView(this).apply {

            setBackgroundColor(Color.WHITE)

            // Avoid Android autofill on shared car displays.
            importantForAutofill =
                View.IMPORTANT_FOR_AUTOFILL_NO_EXCLUDE_DESCENDANTS

            settings.javaScriptEnabled = true
            settings.domStorageEnabled = true
            settings.loadsImagesAutomatically = true
            settings.useWideViewPort = true
            settings.loadWithOverviewMode = true

            settings.mixedContentMode =
                WebSettings.MIXED_CONTENT_NEVER_ALLOW

            webViewClient = object : WebViewClient() {

                override fun onPageStarted(
                    view: WebView?,
                    url: String?,
                    favicon: android.graphics.Bitmap?
                ) {
                    address.setText(url ?: "")
                    super.onPageStarted(view, url, favicon)
                }

                override fun onPageFinished(
                    view: WebView?,
                    url: String?
                ) {
                    address.setText(url ?: "")
                }
            }

            webChromeClient = object : WebChromeClient() {

                override fun onProgressChanged(
                    view: WebView?,
                    newProgress: Int
                ) {
                    brand.text =
                        if (newProgress < 100) {
                            "AETHER · $newProgress%"
                        } else {
                            "AETHER"
                        }
                }
            }
        }

        root.addView(
            web,
            LinearLayout.LayoutParams(
                -1,
                0,
                1f
            ).apply {
                topMargin = dp(10)
            }
        )

        val nav = LinearLayout(this).apply {
            gravity = Gravity.CENTER
            setPadding(0, dp(4), 0, 0)
        }

        nav.addView(
            button("‹").apply {
                setOnClickListener {
                    if (web.canGoBack()) {
                        web.goBack()
                    }
                }
            },
            LinearLayout.LayoutParams(
                0,
                carDp(44, 64),
                1f
            )
        )

        nav.addView(
            button("›").apply {
                setOnClickListener {
                    if (web.canGoForward()) {
                        web.goForward()
                    }
                }
            },
            LinearLayout.LayoutParams(
                0,
                carDp(44, 64),
                1f
            )
        )

        nav.addView(
            button("⟳").apply {
                setOnClickListener {
                    web.reload()
                }
            },
            LinearLayout.LayoutParams(
                0,
                carDp(44, 64),
                1f
            )
        )

        nav.addView(
            button("▤").apply {
                setOnClickListener {
                    toggleDesktop()
                }
            },
            LinearLayout.LayoutParams(
                0,
                carDp(44, 64),
                1f
            )
        )

        root.addView(nav)

        setContentView(root)
    }

    private fun button(s: String) =
        TextView(this).apply {
            text = s
            textSize = if (carMode) 24f else 23f
            gravity = Gravity.CENTER
            setTextColor(Color.WHITE)
            background = shape(panel, 14)
            isClickable = true
            isFocusable = true
        }

    private fun navigate(raw: String) {
        val q = raw.trim()

        if (q.isEmpty()) return

        val url = when {
            q.startsWith("https://") ||
            q.startsWith("http://") -> q

            q.contains(" ") || !q.contains(".") ->
                "https://www.google.com/search?q=" +
                    android.net.Uri.encode(q)

            else -> "https://$q"
        }

        web.loadUrl(url)
        address.clearFocus()
    }

    private fun toggleDesktop() {
        desktop = !desktop

        web.settings.userAgentString =
            if (desktop) {
                WebSettings.getDefaultUserAgent(this)
                    .replace("Mobile", "")
                    .replace("Android", "")
            } else {
                WebSettings.getDefaultUserAgent(this)
            }

        Toast.makeText(
            this,
            if (desktop) "Desktop mode on" else "Mobile mode on",
            Toast.LENGTH_SHORT
        ).show()

        web.reload()
    }

    override fun onSaveInstanceState(outState: Bundle) {
        web.saveState(outState)
        super.onSaveInstanceState(outState)
    }

    @Deprecated("Deprecated in Android")
    override fun onBackPressed() {
        if (::web.isInitialized && web.canGoBack()) {
            web.goBack()
        } else {
            super.onBackPressed()
        }
    }

    override fun onDestroy() {
        if (::web.isInitialized) {
            web.stopLoading()
            web.destroy()
        }

        super.onDestroy()
    }
}

