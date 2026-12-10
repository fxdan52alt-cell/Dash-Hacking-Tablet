package com.example.dashtablet.feature;

import java.util.regex.Pattern;

/** Metadata for a planned or implemented feature. Display name lang key: feature.dashtablet.&lt;id&gt;. */
public record FeatureInfo(String id, TabletPage category, String englishName, int plannedStage) {
    private static final Pattern ID = Pattern.compile("[a-z][a-z0-9_]*");

    public FeatureInfo {
        if (!ID.matcher(id).matches()) throw new IllegalArgumentException("bad feature id: " + id);
        if (!category.isCategory()) throw new IllegalArgumentException(id + ": not a category page");
        if (englishName == null || englishName.isBlank()) throw new IllegalArgumentException(id + ": no name");
        if (plannedStage < 3 || plannedStage > 9) throw new IllegalArgumentException(id + ": bad stage");
    }

    /** Id as written in FEATURE_MATRIX.md, e.g. PFX-02. */
    public String matrixId() { return id.toUpperCase(java.util.Locale.ROOT).replace('_', '-'); }

    public String nameKey() { return "feature.dashtablet." + id; }
}
