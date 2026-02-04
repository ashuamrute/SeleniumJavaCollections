package org.openqa.selenium.devtools.v142.css.model;

import org.openqa.selenium.Beta;
import org.openqa.selenium.json.JsonInput;

/**
 * Inherited CSS rule collection from ancestor node.
 */
public class InheritedStyleEntry {

    private final java.util.Optional<org.openqa.selenium.devtools.v142.css.model.CSSStyle> inlineStyle;

    private final java.util.List<org.openqa.selenium.devtools.v142.css.model.RuleMatch> matchedCSSRules;

    public InheritedStyleEntry(java.util.Optional<org.openqa.selenium.devtools.v142.css.model.CSSStyle> inlineStyle, java.util.List<org.openqa.selenium.devtools.v142.css.model.RuleMatch> matchedCSSRules) {
        this.inlineStyle = inlineStyle;
        this.matchedCSSRules = java.util.Objects.requireNonNull(matchedCSSRules, "matchedCSSRules is required");
    }

    /**
     * The ancestor node's inline style, if any, in the style inheritance chain.
     */
    public java.util.Optional<org.openqa.selenium.devtools.v142.css.model.CSSStyle> getInlineStyle() {
        return inlineStyle;
    }

    /**
     * Matches of CSS rules matching the ancestor node in the style inheritance chain.
     */
    public java.util.List<org.openqa.selenium.devtools.v142.css.model.RuleMatch> getMatchedCSSRules() {
        return matchedCSSRules;
    }

    private static InheritedStyleEntry fromJson(JsonInput input) {
        java.util.Optional<org.openqa.selenium.devtools.v142.css.model.CSSStyle> inlineStyle = java.util.Optional.empty();
        java.util.List<org.openqa.selenium.devtools.v142.css.model.RuleMatch> matchedCSSRules = null;
        input.beginObject();
        while (input.hasNext()) {
            switch(input.nextName()) {
                case "inlineStyle":
                    inlineStyle = java.util.Optional.ofNullable(input.read(org.openqa.selenium.devtools.v142.css.model.CSSStyle.class));
                    break;
                case "matchedCSSRules":
                    matchedCSSRules = input.readArray(org.openqa.selenium.devtools.v142.css.model.RuleMatch.class);
                    break;
                default:
                    input.skipValue();
                    break;
            }
        }
        input.endObject();
        return new InheritedStyleEntry(inlineStyle, matchedCSSRules);
    }
}
