package org.fossify.phone.helpers

import android.graphics.Canvas
import android.graphics.Paint
import android.graphics.Rect
import android.graphics.Typeface
import android.util.TypedValue
import android.view.View
import androidx.core.graphics.ColorUtils
import androidx.recyclerview.widget.RecyclerView
import org.fossify.commons.extensions.adjustAlpha
import org.fossify.commons.extensions.getProperBackgroundColor
import org.fossify.commons.extensions.getProperPrimaryColor
import org.fossify.commons.extensions.getProperTextColor
import org.fossify.commons.helpers.VIEW_TYPE_GRID
import org.fossify.commons.models.contacts.Contact
import org.fossify.phone.adapters.ContactsAdapter
import org.fossify.phone.dialogs.DPAD_OTHER_LETTER

/** Same first letter as the list's fast scroller and the "Ab" jump (accents removed), anything else than A–Z under "#". */
fun Contact.dpadLetter(): String {
    val letter = getFirstLetter()
    return if (letter.length == 1 && letter[0] in 'A'..'Z') letter else DPAD_OTHER_LETTER
}

/**
 * The contact list split by first letters (like in DumberKit Contacts): a small letter with a thin line above the first contact of each letter.
 * Drawn as a decoration, not as list items, so focus, positions and the "Ab" jump work as before. Hidden while
 * searching (the results aren't in alphabetical order) and in the grid view.
 */
class LetterHeaders : RecyclerView.ItemDecoration() {
    private val textPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply { typeface = Typeface.DEFAULT_BOLD }
    private val linePaint = Paint()

    override fun getItemOffsets(outRect: Rect, view: View, parent: RecyclerView, state: RecyclerView.State) {
        val position = parent.getChildAdapterPosition(view)
        outRect.top = if (hasHeader(parent, position)) headerHeight(parent) else 0
    }

    override fun onDraw(canvas: Canvas, parent: RecyclerView, state: RecyclerView.State) {
        val adapter = parent.adapter as? ContactsAdapter ?: return
        val context = parent.context
        val dp = context.resources.displayMetrics.density
        val padding = context.resources.getDimension(org.fossify.phone.R.dimen.dpad_list_row_padding_horizontal)
        textPaint.color = readableColor(context.getProperPrimaryColor(), context.getProperTextColor(), context.getProperBackgroundColor())
        textPaint.textSize = TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_SP, 13f, context.resources.displayMetrics)
        linePaint.color = context.getProperTextColor().adjustAlpha(0.2f)
        linePaint.strokeWidth = dp

        for (i in 0 until parent.childCount) {
            val child = parent.getChildAt(i)
            val position = parent.getChildAdapterPosition(child)
            if (!hasHeader(parent, position)) {
                continue
            }

            val letter = adapter.contacts[position].dpadLetter()
            val top = child.top + child.translationY - headerHeight(parent)
            val baseline = top + headerHeight(parent) / 2f - (textPaint.descent() + textPaint.ascent()) / 2f
            canvas.drawText(letter, padding, baseline, textPaint)

            val lineStart = padding + textPaint.measureText(letter) + 8 * dp
            val lineY = top + headerHeight(parent) / 2f
            canvas.drawLine(lineStart, lineY, parent.width - padding, lineY, linePaint)
        }
    }

    private fun hasHeader(parent: RecyclerView, position: Int): Boolean {
        val adapter = parent.adapter as? ContactsAdapter ?: return false
        if (position == RecyclerView.NO_POSITION || adapter.isFiltered || adapter.viewType == VIEW_TYPE_GRID) {
            return false
        }

        val contacts = adapter.contacts
        if (position !in contacts.indices) {
            return false
        }
        return position == 0 || contacts[position].dpadLetter() != contacts[position - 1].dpadLetter()
    }

    /** The app's color, lightened towards the text color until the small letter stands out (dark green on dark). */
    private fun readableColor(color: Int, textColor: Int, background: Int): Int {
        var result = color
        var ratio = 0f
        while (ColorUtils.calculateContrast(result, background or 0xFF000000.toInt()) < 4.5 && ratio < 1f) {
            ratio += 0.1f
            result = ColorUtils.blendARGB(color, textColor, ratio)
        }
        return result
    }

    private fun headerHeight(parent: RecyclerView) = (24 * parent.resources.displayMetrics.density).toInt()
}
