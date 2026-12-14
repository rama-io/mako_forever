package com.rama.mako_forever.widgets;

import android.content.Context;
import android.util.AttributeSet;

import com.rama.mako_forever.R;

public class WdCheckbox extends WdCompound {
    public WdCheckbox(Context context) {
        this(context, null);
    }

    public WdCheckbox(Context context, AttributeSet attrs) {
        super(context, attrs, R.layout.wd_checkbox, true, "android.widget.CheckBox");
    }
}
