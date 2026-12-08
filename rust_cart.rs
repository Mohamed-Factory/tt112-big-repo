pub struct RustCart {
    items: Vec<String>,
}

impl RustCart {
    pub fn rust_add_item(&mut self, item: String) {
        self.items.push(item);
    }

    pub fn rust_remove_item(&mut self, item: &str) {
        self.items.retain(|x| x != item);
    }
}

pub trait Describe {
    fn rust_describe(&self) -> String;
}

impl Describe for RustCart {
    fn rust_describe(&self) -> String {
        format!("{} items", self.items.len())
    }
}
