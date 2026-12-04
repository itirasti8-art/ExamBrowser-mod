package com.bhakti.exambrowser

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.View
import android.view.Gravity
import android.view.KeyEvent
import android.view.inputmethod.EditorInfo
import android.widget.*
import android.webkit.*

class MainActivity : Activity() {

    private lateinit var browser: WebView
    private lateinit var address: EditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(Color.rgb(15, 18, 28))
        }

        val header = TextView(this).apply {
            text = "EXAM BROWSER MOD"
            textSize = 19f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
            setPadding(12, 18, 12, 18)
        }

        val bar = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            setPadding(8, 8, 8, 8)
        }

        address = EditText(this).apply {
            hint = "Masukkan alamat website"
            textSize = 14f
            singleLine = true
            setTextColor(Color.WHITE)
            setHintTextColor(Color.LTGRAY)
            setBackgroundColor(Color.rgb(38, 43, 58))
            imeOptions = EditorInfo.IME_ACTION_GO
        }

        val go = Button(this).apply {
            text = "GO"
            setOnClickListener { openPage() }
        }

        bar.addView(address, LinearLayout.LayoutParams(0, 52, 1f))
        bar.addView(go)

        browser = WebView(this).apply {
            settings.javaScriptEnabled = true
            settings.domStorageEnabled = true
            webViewClient = object : WebViewClient() {
                override fun onPageFinished(view: WebView?, url: String?) {
                    address.setText(url ?: "")
                }
            }
            loadUrl("https://www.google.com")
        }

        address.setOnEditorActionListener { _, action, _ ->
            if (action == EditorInfo.IME_ACTION_GO) {
                openPage()
                true
            } else false
        }

        val controls = LinearLayout(this).apply {
            gravity = Gravity.CENTER
        }

        val back = Button(this).apply {
            text = "BACK"
            setOnClickListener {
                if (browser.canGoBack()) browser.goBack()
            }
        }

        val refresh = Button(this).apply {
            text = "REFRESH"
            setOnClickListener { browser.reload() }
        }

        controls.addView(back)
        controls.addView(refresh)

        root.addView(header)
        root.addView(bar)
        root.addView(controls)
        root.addView(browser, LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT, 0, 1f
        ))

        setContentView(root)
    }

    private fun openPage() {
        var url = address.text.toString().trim()
        if (url.isEmpty()) return

        if (!url.startsWith("https://") && !url.startsWith("http://")) {
            url = if (url.contains(".") && !url.contains(" ")) {
                "https://$url"
            } else {
                "https://www.google.com/search?q=" +
                    java.net.URLEncoder.encode(url, "UTF-8")
            }
        }

        browser.loadUrl(url)
    }

    override fun onBackPressed() {
        if (::browser.isInitialized && browser.canGoBack()) {
            browser.goBack()
        } else {
            super.onBackPressed()
        }
    }
}
