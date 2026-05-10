from Estore.customer import Customer

class ShoppingCart(Customer):
    def __init__(self,Item):
        self.item = Item