package com.bionicpanda.aquapets.widgets;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.widget.ProgressBar;

/* loaded from: classes.dex */
public class TextProgressBar extends ProgressBar {
    private String text;
    private final Paint textPaint;

    public TextProgressBar(Context context) {
        super(context);
        this.text = "HP";
        this.textPaint = new Paint();
        this.textPaint.setAntiAlias(true);
        this.textPaint.setColor(-16777216);
    }

    public TextProgressBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.text = "HP";
        this.textPaint = new Paint();
        this.textPaint.setAntiAlias(true);
        this.textPaint.setColor(-16777216);
    }

    public TextProgressBar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.text = "HP";
        this.textPaint = new Paint();
        this.textPaint.setAntiAlias(true);
        this.textPaint.setSubpixelText(true);
        this.textPaint.setColor(-16777216);
    }

    @Override // android.widget.ProgressBar, android.view.View
    protected synchronized void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        Rect textBounds = new Rect();
        this.textPaint.getTextBounds(this.text, 0, this.text.length(), textBounds);
        canvas.drawText(this.text, (getWidth() / 2) - textBounds.centerX(), (getHeight() / 2) - textBounds.centerY(), this.textPaint);
    }

    public synchronized void setText(String str) {
        this.text = str;
        drawableStateChanged();
        invalidate();
    }

    public void setTypeFace(Typeface typeface) {
        this.textPaint.setTypeface(typeface);
    }

    public void setTextColor(int i) {
        this.textPaint.setColor(i);
        drawableStateChanged();
    }

    public void setTextSize(float f) {
        this.textPaint.setTextSize(f);
    }

    public void setTextBold(Boolean bool) {
        this.textPaint.setFakeBoldText(bool.booleanValue());
    }
}
