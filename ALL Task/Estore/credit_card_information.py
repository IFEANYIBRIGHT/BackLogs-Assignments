from Estore.billing_info import BillingInformation

class CreditCardInfo(BillingInformation):
    def __init__(self,cvv,card_expiration,credit_card_number,name,CardType):
        self.cvv = cvv
        self.card_expiration = card_expiration
        self.credit_card_number = credit_card_number
        self.name = name
        self.card_type = CardType
