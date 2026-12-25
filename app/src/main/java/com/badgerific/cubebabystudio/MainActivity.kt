package com.badgerific.cubebabystudio

import android.app.Activity
import android.content.Context
import android.hardware.usb.UsbManager
import android.media.midi.MidiDevice
import android.media.midi.MidiManager
import android.os.Bundle
import android.view.Gravity
import android.view.View
import android.widget.Button
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView

class MainActivity : Activity() {
    private lateinit var status: TextView
    private lateinit var midiManager: MidiManager
    private var openedDevice: MidiDevice? = null

    private val bg = 0xFF101318.toInt()
    private val panel = 0xFF1B222B.toInt()
    private val accent = 0xFF69D2A3.toInt()
    private val white = 0xFFF2F5F7.toInt()
    private val muted = 0xFF9AA6B2.toInt()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        midiManager = getSystemService(Context.MIDI_SERVICE) as MidiManager
        buildUi()
        refreshDevices()
    }

    private fun buildUi() {
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(bg)
            setPadding(dp(20), dp(22), dp(20), dp(20))
        }
        val scroll = ScrollView(this)
        val content = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL }

        content.addView(label("CUBE BABY STUDIO", 24, white, true))
        content.addView(label("Ad-free pedal editor • USB OTG", 14, muted))
        content.addView(space(20))
        status = label("Checking USB MIDI…", 15, accent, true)
        content.addView(card(status))
        content.addView(space(12))
        content.addView(actionButton("SCAN USB MIDI DEVICES") { refreshDevices() })
        content.addView(space(20))
        content.addView(label("PRESET WORKSPACE", 13, muted, true))
        content.addView(space(8))
        listOf("A", "B", "C").forEach { slot ->
            val item = LinearLayout(this).apply {
                orientation = LinearLayout.VERTICAL
                setPadding(dp(16), dp(14), dp(16), dp(14))
                setBackgroundColor(panel)
            }
            item.addView(label("Preset $slot", 18, white, true))
            item.addView(label("Hardware editing will unlock after protocol validation.", 13, muted))
            content.addView(item, matchWrap())
            content.addView(space(8))
        }
        content.addView(space(14))
        content.addView(label("LOCAL LIBRARY", 13, muted, true))
        content.addView(space(8))
        content.addView(card(label("Preset files and pedal backups will be stored locally.", 14, white)))
        content.addView(space(14))
        content.addView(label("SAFE WRITES", 13, muted, true))
        content.addView(space(8))
        content.addView(card(label("Backup → Preview → Confirm → Write → Verify. IR and preset writes remain disabled until tested.", 14, white)))
        scroll.addView(content)
        root.addView(scroll, LinearLayout.LayoutParams(-1, 0, 1f))
        setContentView(root)
    }

    private fun refreshDevices() {
        val devices = midiManager.devices
        val usb = getSystemService(Context.USB_SERVICE) as UsbManager
        val usbCount = usb.deviceList.size
        status.text = when {
            devices.isNotEmpty() -> "USB MIDI available: ${devices.size} device(s). Select/connection support is next."
            usbCount > 0 -> "USB device detected (${usbCount}), but Android reports no MIDI interface yet."
            else -> "No MIDI device found. Connect Cube Baby with OTG, then scan again."
        }
    }

    private fun label(text: String, size: Int, color: Int, bold: Boolean = false) =
        TextView(this).apply {
            this.text = text
            textSize = size.toFloat()
            setTextColor(color)
            if (bold) setTypeface(typeface, android.graphics.Typeface.BOLD)
        }

    private fun card(view: View) = LinearLayout(this).apply {
        setPadding(dp(16), dp(16), dp(16), dp(16))
        setBackgroundColor(panel)
        addView(view)
    }

    private fun actionButton(text: String, action: () -> Unit) = Button(this).apply {
        this.text = text
        setTextColor(bg)
        setBackgroundColor(accent)
        setOnClickListener { action() }
    }

    private fun space(h: Int) = View(this).apply {
        layoutParams = LinearLayout.LayoutParams(1, dp(h))
    }

    private fun matchWrap() = LinearLayout.LayoutParams(-1, -2)
    private fun dp(v: Int) = (v * resources.displayMetrics.density).toInt()

    override fun onDestroy() {
        openedDevice?.close()
        super.onDestroy()
    }
}
