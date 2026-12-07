package com.jwebmp.core.base.interfaces;

import com.jwebmp.core.base.html.interfaces.children.*;
import com.jwebmp.core.base.html.interfaces.children.generics.*;

/**
 * Interface that denotes the type of Icon
 */
public interface IIcon<C, J extends IComponentBase<J> & IIcon<C, J>>
        extends FormChildren, BodyChildren, ParagraphChildren, PhraseChildren, ListItemChildren, ListChildren {
    /**
     * Checks whether the icon implementation returns a null CSS class name.
     *
     * @return {@code true} when {@link #getClassName()} returns {@code null}
     */
    default boolean isCssClass() {
        return getClassName() == null;
    }

    /**
     * Returns the CSS class advertised by the icon implementation.
     *
     * @return the class name, or {@code null} when unspecified
     */
    String getClassName();

    /**
     * Returns the component used to render this icon.
     *
     * @return the icon component supplied by the implementation
     */
    IComponentHierarchyBase<?, ?> getIconComponent();
}
