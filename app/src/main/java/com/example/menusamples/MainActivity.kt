package com.example.menusamples

import android.os.Bundle
import android.view.ContextMenu
import android.view.Menu
import android.view.MenuItem
import android.view.View
import android.widget.Button
import android.widget.PopupMenu
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // CONTEXT MENU: appears when the user long-presses this view
        val textView = findViewById<TextView>(R.id.textview)
        registerForContextMenu(textView)

        // POPUP MENU: appears next to the button when it is tapped
        val btnPopup = findViewById<Button>(R.id.btnPopup)
        btnPopup.setOnClickListener { anchor ->
            val popup = PopupMenu(this, anchor)
            popup.menuInflater.inflate(R.menu.popup_menu, popup.menu)
            popup.setOnMenuItemClickListener { item ->
                when (item.itemId) {
                    R.id.pop_edit -> toast("Edit selected")
                    R.id.pop_rename -> toast("Rename selected")
                    R.id.pop_remove -> toast("Remove selected")
                }
                true
            }
            popup.show()
        }
    }

    // OPTIONS MENU (top bar)
    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.options_menu, menu)
        return super.onCreateOptionsMenu(menu)
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        when (item.itemId) {
            R.id.settings -> toast("Settings Selected")
            R.id.about -> toast("About Selected")
            R.id.exit -> finish()
        }
        return super.onOptionsItemSelected(item)
    }

    // CONTEXT MENU: builds the menu when the long-press happens
    override fun onCreateContextMenu(
        menu: ContextMenu?, v: View?, menuInfo: ContextMenu.ContextMenuInfo?
    ) {
        super.onCreateContextMenu(menu, v, menuInfo)
        menu?.setHeaderTitle("Choose an action")
        menuInflater.inflate(R.menu.context_menu, menu)
    }

    // CONTEXT MENU: runs when one of its items is tapped
    override fun onContextItemSelected(item: MenuItem): Boolean {
        when (item.itemId) {
            R.id.ctx_copy -> toast("Copy selected")
            R.id.ctx_share -> toast("Share selected")
            R.id.ctx_delete -> toast("Delete selected")
        }
        return super.onContextItemSelected(item)
    }

    private fun toast(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
    }
}