package com.example.recloopmart.ui

import android.view.MotionEvent
import android.view.View
import android.widget.FrameLayout
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.LifecycleOwner
import androidx.lifecycle.ViewModelProvider
import com.example.recloopmart.R
import com.example.recloopmart.viewmodel.AiAssistantViewModel

object AiAssistantHelper {
    fun attach(activity: AppCompatActivity) {
        val root = activity.findViewById<View>(android.R.id.content) as FrameLayout
        val bubble = activity.layoutInflater.inflate(R.layout.include_ai_bubble, root, false)
        root.addView(bubble)

        val vm = ViewModelProvider(activity)[AiAssistantViewModel::class.java]

        val container = bubble.findViewById<View>(R.id.aiBubbleContainer)
        val iv = bubble.findViewById<View>(R.id.ivAiBubble)
        val menu = bubble.findViewById<View>(R.id.aiMenu)

        iv.setOnClickListener { vm.toggleMenu() }

        vm.menuVisible.observe(activity as LifecycleOwner) { visible ->
            menu.visibility = if (visible) View.VISIBLE else View.GONE
        }

        // drag handler with edge snapping
        var dX = 0f; var dY = 0f
        iv.setOnTouchListener { v, event ->
            when (event.action) {
                MotionEvent.ACTION_DOWN -> {
                    dX = container.x - event.rawX
                    dY = container.y - event.rawY
                    true
                }
                MotionEvent.ACTION_MOVE -> {
                    container.x = event.rawX + dX
                    container.y = event.rawY + dY
                    true
                }
                MotionEvent.ACTION_UP -> {
                    val parent = (container.parent as View)
                    val midX = parent.width / 2f
                    container.x = if (container.x + container.width / 2f <= midX) 16f else parent.width - container.width - 16f
                    val topBound = 16f
                    val bottomBound = parent.height - container.height - 96f
                    if (container.y < topBound) container.y = topBound
                    if (container.y > bottomBound) container.y = bottomBound
                    true
                }
                else -> false
            }
        }

        // menu items
        bubble.findViewById<View>(R.id.btnCompare).setOnClickListener { vm.toggleMenu() }
        bubble.findViewById<View>(R.id.btnAnalyze).setOnClickListener { vm.toggleMenu() }
        bubble.findViewById<View>(R.id.btnChat).setOnClickListener { vm.toggleMenu() }
    }
}


