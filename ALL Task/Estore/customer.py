from Estore.user import User

class Customer(User):
    def __init__(self, Billing_information,Shopping_cart):
        self.shopping_cart = Shopping_cart
        self.billing_information = Billing_information
