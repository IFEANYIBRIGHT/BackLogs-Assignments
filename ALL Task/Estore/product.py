from Estore.item import Item

class Product(Item):
    def __init__(self, product_id, product_name, price, product_description, ProductCategory):
        self.product_id = product_id
        self.product_name = product_name
        self.price = price
        self.product_description = product_description
        self.ProductCategory = ProductCategory