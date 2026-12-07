/*
 * Copyright (C) 2017 GedMarc
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program.  If not, see <http://www.gnu.org/licenses/>.
 */
package com.jwebmp.core.base.interfaces;

import com.jwebmp.core.base.html.interfaces.GlobalChildren;
import com.jwebmp.core.base.references.CSSReference;
import com.jwebmp.core.base.references.JavascriptReference;
import com.jwebmp.core.base.servlets.interfaces.ICSSComponent;
import com.jwebmp.core.databind.IConfiguration;
import com.jwebmp.core.htmlbuilder.css.themes.Theme;
import com.jwebmp.core.htmlbuilder.javascript.events.interfaces.IEvent;
import com.jwebmp.core.services.IPage;

import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * @param <C> All allowed children
 * @param <J> This Class
 * @author GedMarc
 * @since Sep 26, 2016
 */
@SuppressWarnings("MissingClassJavaDoc")
public interface IComponentHierarchyBase<C extends GlobalChildren, J extends IComponentHierarchyBase<C, J>>
        extends GlobalChildren, CastableComponent<J> {
    /**
     * Takes an instance and wraps around the component
     * <p>
     * e.g. BSRow.wrap(div) = iv class="row"myComponent//div
     *
     * @param component
     * @return
     */
    <T extends IComponentHierarchyBase<?, ?>> T wrap(T component);

    /**
     * Takes all children and embeds them into the current children hierarchy
     * None of the details for the transient container is kept
     * <p>
     * e.g. myComponent.embed(div)
     *
     * @param component
     * @return
     */
    <T extends IComponentHierarchyBase<?, ?>> T embed(T component);

    /**
     * Add a new child to this component
     * <p>
     *
     * @param newChild The child to be added
     *                 <p>
     * @return The new child added
     */
    J add(C newChild);

    /**
     * Adds into a specific pesition
     *
     * @param position
     * @param newChild
     * @return Always this
     */
    J add(Integer position, C newChild);

    /**
     * Returns null sets the text
     *
     * @param text
     * @return
     */
    J add(String text);

    /**
     * Adds the given CSS Class Name with the given references
     * <p>
     *
     * @param classComponent
     * @return
     */
    J addClass(ICSSComponent<?> classComponent);

    /**
     * @return the named data objects collected from this component and its descendants
     */
    Map<String, Object> getAngularObjectsAll();

    /**
     * @return the immediate children in their current order
     */
    List<C> getChildren();

    /**
     * @return the unique set containing this component and its descendants
     */
    Set<IComponentHierarchyBase<?, ?>> getChildrenHierarchy();

    /**
     * @param includeSelf whether to include this component
     * @return the unique set of matching components in the hierarchy
     */
    Set<IComponentHierarchyBase<?, ?>> getChildrenHierarchy(boolean includeSelf);

    /**
     * Adds the descendants of this component to the supplied set.
     *
     * @param componentsToAddTo the mutable set to extend
     * @return the supplied set
     */
    Set<IComponentHierarchyBase<?, ?>> getChildrenHierarchy(Set<IComponentHierarchyBase<?, ?>> componentsToAddTo);

    /**
     * @return CSS resource references required by the component hierarchy
     */
    Set<CSSReference> getCssReferencesAll();

    /**
     * @return the set of events registered throughout the component hierarchy
     */
    Set<IEvent<?, ?>> getEventsAll();

    /**
     * @return JavaScript resource references required by the component hierarchy
     */
    Set<JavascriptReference> getJavascriptReferencesAll();

    /**
     * @return the page associated with this component
     */
    IPage<?> getPage();

    /**
     * @return the parent component, or {@code null} if the component has no parent
     */
    IComponentHierarchyBase<?, ?> getParent();

    /**
     * @return the script fragments collected from the component hierarchy and its features and events
     */
    Set<StringBuilder> getQueriesAll();

    /**
     * @return the JavaScript variable declarations collected from the component hierarchy
     */
    Set<String> getVariablesAll();

    /**
     * @param events the events for a loading component when the implementation supplies one
     * @return a loading component, or {@code null} when unavailable
     */
    IComponentHierarchyBase<C, ?> getLoadingPart(IEvent... events);

    /**
     * Returns if this object has children or not
     * <p>
     *
     * @return true if there are children attached
     */
    boolean hasChildren();

    /**
     * Takes a component off this components child list
     * <p>
     *
     * @param childToRemove The child object to remove from this list
     *                      <p>
     * @return True if the child was part of this components children's list
     */
    boolean remove(C childToRemove);

    /**
     * *
     * Returns all the JavaScript for all the components
     *
     * @return
     */
    StringBuilder renderJavascriptAll();

    /**
     * @param page the page to associate with the hierarchy, or {@code null} to reset the association
     * @return this component
     */
    J setPage(IPage<?> page);

    /**
     * @param parent the parent reference, or {@code null} to clear it
     * @return this component
     */
    J setParent(IComponentHierarchyBase<?, ?> parent);

    /**
     * @param tiny whether to use compact HTML for this component and its descendants
     * @return this component
     */
    J setTiny(boolean tiny);

    /**
     * Adds a class name to the class list
     * <p>
     *
     * @param className The class name to add
     *                  <p>
     * @return True if it was added, false if it already existed
     */
    J addClass(String className);

    /**
     * Removes a class name from this component
     * <p>
     *
     * @param className Class Name to Remove
     *                  <p>
     * @return True if the class was removed, False if the class was not part of the collection
     */
    J removeClass(String className);

    /**
     * Removes the classes from the component
     *
     * @param className  class name
     * @param classNames more class names
     * @return This object
     */
    J removeClass(String className, String... classNames);

    /**
     * Removes the classes from the component
     *
     * @param className  class name
     * @param classNames more class names
     * @return This object
     */
    J removeClass(Enum<?> className, Enum<?>... classNames);

    /**
     * Enumeration to remove
     *
     * @param className
     * @return
     */
    boolean removeClass(Enum<?> className);

    /**
     * @param id the identifier to assign for this component
     * @return this component
     */
    J setID(String id);

    /**
     * Adds a class name with the given css class name compatible
     *
     * @param className
     * @return
     */
    J addClass(ICssClassName className);

    /**
     * Adds a class name with the given css class name compatible
     *
     * @param className
     * @return
     */
    J addClass(ICssClassName className, ICssClassName... classNames);

    /**
     * @return the CSS class names assigned to this component
     */
    Set<String> getClasses();

    /**
     * @param classes the replacement CSS class names
     * @return this component
     */
    J setClasses(Set<String> classes);

    /**
     * Set the theme applied to this component
     * <p>
     *
     * @param theme The JQuery UI theme to apply to the component
     * @return This Class
     */
    J addTheme(Theme theme);

    /**
     * Returns the first parent in the chain of the class type
     *
     * @param <T>        The class type
     * @param parentType The type to look for
     * @return
     */
    <T extends IComponentHierarchyBase<?, ?>> T findParent(Class<T> parentType);

    /**
     * Method findChild ...
     *
     * @param childType of type Class T
     * @return T
     */
    <T extends IComponentHierarchyBase<?, ?>> T findChild(Class<T> childType);

    /**
     * Returns a property of the first child in the current child chain
     *
     * @param propertyName
     * @param returnBool
     * @return
     */
    boolean readChildrenPropertyFirstResult(String propertyName, boolean returnBool);

    /**
     * @return whether this component renders its children
     */
    boolean isRenderChildren();

    /**
     * @param renderChildren whether subsequent rendering includes this component's children
     * @return this component
     */
    J setRenderChildren(boolean renderChildren);

    /**
     * @return the configuration objects assigned to this component
     */
    Set<IConfiguration> getConfigurations();

    /**
     * Adds a custom configuration component to this object for rendering instructions
     *
     * @param configuration
     * @return
     */
    J addConfiguration(IConfiguration configuration);

    /**
     * @param <T> the requested configuration type
     * @param configurationType the class or interface used to filter configurations
     * @param childrenHierarchy whether to include descendants as well as this component
     * @return configurations assignable to the requested type
     */
    <T> Set<T> getConfigurations(Class<T> configurationType, boolean childrenHierarchy);

    /**
     * @param <T> the requested configuration type
     * @param configurationType the class or interface used to filter configurations
     * @return configurations assignable to the requested type on this component
     */
    default <T> Set<T> getConfigurations(Class<T> configurationType) {
        return getConfigurations(configurationType, false);
    }
}
