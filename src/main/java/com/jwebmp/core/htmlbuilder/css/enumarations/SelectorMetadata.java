package com.jwebmp.core.htmlbuilder.css.enumarations;

final class SelectorMetadata {
    final CSSTypePosition position;
    double version;
    String name;

    SelectorMetadata(double version, String name, CSSTypePosition position) {
        this.version = version;
        this.name = name;
        this.position = position;
    }
}
