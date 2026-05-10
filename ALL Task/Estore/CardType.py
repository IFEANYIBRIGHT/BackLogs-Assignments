from Estore.credit_card_information import CreditCardInfo

from enum import Enum

class CardType(CreditCardInfo,Enum):
         MASTER_CARD = "MASTER CARD"
         VISA_CARD = "VISA CARD"
         VERVE = "VERVE"
         AMERICA_EXPRESS = "AMERICA EXPRESS"