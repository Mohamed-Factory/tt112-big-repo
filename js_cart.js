class JsCart {
  constructor() { this.items = []; }
  jsAddItem(item) {
    this.items.push(item);
  }
  jsRemoveItem(item) {
    this.items = this.items.filter((x) => x !== item);
  }
}
module.exports = { JsCart };
