/*
 * Copyright (C) 2010-2017 Alibaba Group Holding Limited.
 */

package com.aliyun.svideo.editor.view;
/**
 * NOTE: item order must match
 */
public enum UIEditorPage {
    FILTER_EFFECT,
    OVERLAY,

    AUDIO_MIX,
    PAINT,
    TIME,
    TRANSITION,
    FONT,
    CAPTION,
    MV;
    public static UIEditorPage get(int index) {
        return values()[index];
    }

    public int index() {
        return ordinal();
    }
}
