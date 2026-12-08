class PyCart:
    def __init__(self):
        self.items = []

    def py_add_item(self, item):
        self.items.append(item)

    def py_remove_item(self, item):
        if item in self.items:
            self.items.remove(item)
