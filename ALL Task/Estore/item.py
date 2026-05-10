from Estore.shopping_cart import ShoppingCart

class Item(ShoppingCart):
    def __init__(self,quantity_product,Product):
        self.qty = quantity_product
        self.product = Product