<?php

class PhpCart
{
    private array $items = [];

    public function phpAddItem(string $item): void
    {
        $this->items[] = $item;
    }

    public function phpRemoveItem(string $item): void
    {
        $this->items = array_values(array_filter($this->items, fn($x) => $x !== $item));
    }
}
