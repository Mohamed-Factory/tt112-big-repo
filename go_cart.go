package cart

type GoCart struct {
	items []string
}

func (c *GoCart) GoAddItem(item string) {
	c.items = append(c.items, item)
}

func (c *GoCart) GoRemoveItem(item string) {
	out := c.items[:0]
	for _, x := range c.items {
		if x != item {
			out = append(out, x)
		}
	}
	c.items = out
}
