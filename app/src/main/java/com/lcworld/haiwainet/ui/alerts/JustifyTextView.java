package com.lcworld.haiwainet.ui.alerts;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.text.Layout;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.util.AttributeSet;
import android.widget.TextView;

import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.framework.util.ScreenUtil;
import com.lcworld.haiwainet.framework.widget.MyTypefaceSpan;
import com.lcworld.haiwainet.framework.widget.SuperScriptTextSpan;
import com.zaaach.citypicker.view.TextViewLinesUtil;

import net.lucode.hackware.magicindicator.buildins.UIUtil;

/**
 * @author ccheng
 * @Date 3/18/14
 */
public class JustifyTextView extends TextView {

    private int mLineY;
    private int mViewWidth;
    public static final String TWO_CHINESE_BLANK = "  ";
    private Typeface boldType;
    private String time;
    private String title;
    private TextPaint textPaint;
    private int isPrimary;
    private int sum;
    private int fontState;
    private int fontSize14;
    private int fontSize16;
    private int textViewLines;
    private Typeface biaoType;

    public JustifyTextView(Context context, AttributeSet attrs) {
        super(context, attrs);
        fontSize14 = ScreenUtil.dip2px(context, 14);
        fontSize16 = ScreenUtil.dip2px(context, 16);
    }

    @Override
    protected void onLayout(boolean changed, int left, int top, int right,
                            int bottom) {
        super.onLayout(changed, left, top, right, bottom);
    }

    @Override
    protected void onDraw(Canvas canvas) {
        TextPaint paint = getPaint();
        paint.setColor(getCurrentTextColor());
        paint.drawableState = getDrawableState();
        mViewWidth = getMeasuredWidth();
        String text = getText().toString();
        mLineY = 0;
        mLineY += getTextSize();
        Layout layout = getLayout();

        // layout.getLayout()在4.4.3出现NullPointerException
        if (layout == null) {
            return;
        }

        Paint.FontMetrics fm = paint.getFontMetrics();

        int textHeight = (int) (Math.floor(fm.descent - fm.ascent));
        textHeight = (int) (textHeight * layout.getSpacingMultiplier() + layout
                .getSpacingAdd());
        //解决了最后一行文字间距过大的问题
        for (int i = 0; i < layout.getLineCount(); i++) {
            int lineStart = layout.getLineStart(i);
            int lineEnd = layout.getLineEnd(i);
            float width = StaticLayout.getDesiredWidth(text, lineStart,
                    lineEnd, getPaint());
            String line = text.substring(lineStart, lineEnd);
            if (i < layout.getLineCount() - 1) {
                if (needScale(line)) {
                    drawScaledText(canvas, i, lineStart, line, width);
                } else {
                    drawText(canvas, i, lineStart, line);
                }

            } else {
                drawText(canvas, i, lineStart, line);
            }
            mLineY += textHeight;
        }
    }

    public void setSpannableString(int textViewLines, Typeface boldType, Typeface biaoType, String time, String title, String content, int isPrimary) {
        this.textViewLines = textViewLines;
        this.boldType = boldType;
        this.biaoType = biaoType;
        this.time = time;
        this.title = title;
        this.isPrimary = isPrimary;
        this.setText(content);
    }

    private void drawScaledText(Canvas canvas, int lines, int lineStart, String line,
                                float lineWidth) {
        textPaint = getPaint();
        sum = 0;
        sum += lineStart;
        float x = 0;
        if (isFirstLineOfParagraph(lineStart, line)) {
            String blanks = "  ";
            canvas.drawText(blanks, x, mLineY, getPaint());
            float bw = StaticLayout.getDesiredWidth(blanks, getPaint());
            x += bw;

            line = line.substring(3);
        }

        int gapCount = line.length() - 1;
        int i = 0;
        if (line.length() > 2 && line.charAt(0) == 12288
                && line.charAt(1) == 12288) {
            String substring = line.substring(0, 2);
            float cw = StaticLayout.getDesiredWidth(substring, getPaint());
            canvas.drawText(substring, x, mLineY, getPaint());
            x += cw;
            i += 2;
        }

        float d = (mViewWidth - lineWidth) / gapCount;
        /**
         * time  去掉time  非空判断，因为time位置转移
         */
        for (; i < line.length(); i++) {
//            if (!TextUtils.isEmpty(time) && !TextUtils.isEmpty(title) && lines < textViewLines) {
            if (!TextUtils.isEmpty(title) && lines < textViewLines) {
                if (sum < (time.length())) {
                    if (fontState != 1) {
                        fontState = 1;
                        textPaint.setTextSize(fontSize14);
                        textPaint.setTypeface(boldType);
                        if (isPrimary == 0) {
                            textPaint.setColor(Color.parseColor("#6619191B"));
                        } else {
                            textPaint.setColor(Color.parseColor("#FF3E35"));
                        }
                    }
                } else if (sum > time.length() && sum < title.length()) {
                    if (fontState != 2) {
                        textPaint.setTextSize(fontSize16);
                        fontState = 2;
                        textPaint.setTypeface(boldType);
                        if (isPrimary == 0) {
                            textPaint.setColor(Color.parseColor("#19191B"));
                        } else {
                            textPaint.setColor(Color.parseColor("#FF3E35"));
                        }
                    }
                } else {
                    if (fontState != 3) {
                        fontState = 3;
                        textPaint.setTextSize(fontSize16);
                        if (isPrimary == 0) {
                            textPaint.setColor(Color.parseColor("#19191B"));
                        } else {
                            textPaint.setColor(Color.parseColor("#FF3E35"));
                        }
                        textPaint.setTypeface(biaoType);
                    }
                }
            } else {
                if (fontState != 4) {
                    fontState = 4;
                    textPaint.setTextSize(fontSize16);
                    if (isPrimary == 0) {
                        textPaint.setColor(Color.parseColor("#19191B"));
                    } else {
                        textPaint.setColor(Color.parseColor("#FF3E35"));
                    }
                    textPaint.setTypeface(biaoType);
                }
            }
            String c = String.valueOf(line.charAt(i));
            Paint.FontMetrics fm = textPaint.getFontMetrics();
            float textY = mLineY + (fm.descent - fm.ascent) / 2 - fm.descent * 2;
            float cw = StaticLayout.getDesiredWidth(c, textPaint);
            if (sum < 5) {
                canvas.drawText(c, x, textY - 1, textPaint);
            } else {
                canvas.drawText(c, x, textY, textPaint);
            }
            if (sum > 5) {
                x += cw + d;
            } else {
                if (d > 1.7) {
                    x += cw + 1.5789f;
                } else {
                    x += cw + d;
                }
            }
            ++sum;
        }
    }

    private void drawText(Canvas canvas, int lines, int lineStart, String line) {
        textPaint = getPaint();
        sum = 0;
        sum += lineStart;
        float x = 0;
        int i = 0;
        /**
         * time  去掉time  非空判断，因为time位置转移
         */
        for (; i < line.length(); i++) {
//            if (!TextUtils.isEmpty(time) && !TextUtils.isEmpty(title) && lines < textViewLines) {
            if (!TextUtils.isEmpty(title) && lines < textViewLines) {
                if (sum < (time.length())) {
                    if (fontState != 1) {
                        fontState = 1;
                        textPaint.setTextSize(fontSize14);
                        textPaint.setTypeface(boldType);
                        if (isPrimary == 0) {
                            textPaint.setColor(Color.parseColor("#6619191B"));
                        } else {
                            textPaint.setColor(Color.parseColor("#FF3E35"));
                        }
                    }
                } else if (sum > time.length() && sum < title.length()) {
                    if (fontState != 2) {
                        fontState = 2;
                        textPaint.setTextSize(fontSize16);
                        textPaint.setTypeface(boldType);
                        if (isPrimary == 0) {
                            textPaint.setColor(Color.parseColor("#19191B"));
                        } else {
                            textPaint.setColor(Color.parseColor("#FF3E35"));
                        }
                    }
                } else {
                    if (fontState != 3) {
                        fontState = 3;
                        textPaint.setTextSize(fontSize16);
                        if (isPrimary == 0) {
                            textPaint.setColor(Color.parseColor("#19191B"));
                        } else {
                            textPaint.setColor(Color.parseColor("#FF3E35"));
                        }
                        textPaint.setTypeface(biaoType);
                    }
                }
            } else {
                if (fontState != 4) {
                    fontState = 4;
                    textPaint.setTextSize(fontSize16);
                    if (isPrimary == 0) {
                        textPaint.setColor(Color.parseColor("#19191B"));
                    } else {
                        textPaint.setColor(Color.parseColor("#FF3E35"));
                    }
                    textPaint.setTypeface(biaoType);
                }
            }
            String c = String.valueOf(line.charAt(i));
            float cw = StaticLayout.getDesiredWidth(c, getPaint());
            Paint.FontMetrics fm = textPaint.getFontMetrics();
            float textY = mLineY + (fm.descent - fm.ascent) / 2 - fm.descent * 2;
            if (sum < 5) {
                canvas.drawText(c, x, textY - 1, textPaint);
            } else {
                canvas.drawText(c, x, textY, textPaint);
            }
            x += cw;
            ++sum;
        }
    }

    private boolean isFirstLineOfParagraph(int lineStart, String line) {
        return line.length() > 3 && line.charAt(0) == ' '
                && line.charAt(1) == ' ';
    }

    private boolean needScale(String line) {
        if (line == null || line.length() == 0) {
            return false;
        } else {
            return line.charAt(line.length() - 1) != '\n';
        }
    }

}