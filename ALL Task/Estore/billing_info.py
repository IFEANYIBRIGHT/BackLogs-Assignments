from Estore.customer import Customer

class BillingInformation(Customer):
    def __init__(self,receiver_phone_number,receiver_name,delivery_address,CreditCardInfo):
        self.receiver_phone_number = receiver_phone_number
        self.receiver_name = receiver_name
        self.delivery_address = delivery_address
        self.credit_card_info = CreditCardInfo