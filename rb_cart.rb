class RbCart
  def initialize
    @items = []
  end

  def rb_add_item(item)
    @items << item
  end

  def rb_remove_item(item)
    @items.delete(item)
  end
end
