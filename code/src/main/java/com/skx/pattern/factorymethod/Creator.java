package com.skx.pattern.factorymethod;

public abstract class Creator {
    public Product create() {
        Product product = factoryMethod();
        // Hook for shared setup could live here.
        return product;
    }

    protected abstract Product factoryMethod();
}
