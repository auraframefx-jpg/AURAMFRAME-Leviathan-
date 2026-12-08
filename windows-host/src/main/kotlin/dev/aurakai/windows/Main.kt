package dev.aurakai.windows

import dev.aurakai.desktop.WindowsRuntimeAdapter
import java.awt.BorderLayout
import java.awt.Dimension
import java.awt.Font
import javax.swing.BorderFactory
import javax.swing.JButton
import javax.swing.JFrame
import javax.swing.JLabel
import javax.swing.JPanel
import javax.swing.SwingConstants
import javax.swing.SwingUtilities
import javax.swing.UIManager

fun main() {
    SwingUtilities.invokeLater {
        UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName())

        val adapter = WindowsRuntimeAdapter()
        val status = JLabel(adapter.describeHost().displayLabel(), SwingConstants.CENTER).apply {
            font = Font(Font.SANS_SERIF, Font.PLAIN, 15)
        }

        val title = JLabel("A.U.R.A.K.A.I. PHOENIX", SwingConstants.CENTER).apply {
            font = Font(Font.SANS_SERIF, Font.BOLD, 24)
        }
        val subtitle = JLabel(
            "Windows host · Kotlin Multiplatform shared foundation",
            SwingConstants.CENTER
        )

        val refresh = JButton("Refresh host status").apply {
            addActionListener { status.text = adapter.describeHost().displayLabel() }
        }

        val content = JPanel(BorderLayout(12, 18)).apply {
            border = BorderFactory.createEmptyBorder(28, 32, 28, 32)
            add(title, BorderLayout.NORTH)
            add(JPanel(BorderLayout(8, 8)).apply {
                add(subtitle, BorderLayout.NORTH)
                add(status, BorderLayout.CENTER)
                add(refresh, BorderLayout.SOUTH)
            }, BorderLayout.CENTER)
            add(
                JLabel("Kernel authority remains isolated from the desktop presentation layer.", SwingConstants.CENTER),
                BorderLayout.SOUTH
            )
        }

        JFrame("A.U.R.A.K.A.I. — Windows Host").apply {
            defaultCloseOperation = JFrame.EXIT_ON_CLOSE
            minimumSize = Dimension(720, 420)
            setSize(900, 540)
            setLocationRelativeTo(null)
            contentPane = content
            isVisible = true
        }
    }
}
