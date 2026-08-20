import math
from typing import Optional

class LoanProcessingSystem:
    
    MIN_AGE = 18
    MAX_AGE = 65
    MAX_EXISTING_LOAN_THRESHOLD = 500000.0
    MAX_DTI_THRESHOLD = 0.50  # 50%

    def __init__(
        self, 
        customer_id: str, 
        age: int, 
        monthly_salary: float, 
        existing_loan_amount: float, 
        credit_score: int, 
        employment_type: str, 
        requested_loan_amount: float, 
        loan_tenure: int
    ):
       
        if monthly_salary <= 0:
            raise ValueError("Invalid salary: Must be greater than zero.")
        if age < 0 or age > 120:
            raise ValueError("Invalid input handling: Age is out of realistic human bounds.")
        if credit_score < 300 or credit_score > 850:
            raise ValueError("Invalid input handling: Credit score must be between 300 and 850.")
        if requested_loan_amount <= 0 or loan_tenure <= 0:
            raise ValueError("Invalid input handling: Loan amount and tenure must be positive.")
        if employment_type is None:
            raise TypeError("Employment type cannot be None.")

        
        self.customer_id = customer_id
        self.age = age
        self.monthly_salary = monthly_salary
        self.existing_loan_amount = existing_loan_amount
        self.credit_score = credit_score
        self.employment_type = employment_type
        self.requested_loan_amount = requested_loan_amount
        self.loan_tenure = loan_tenure

      
        self.interest_rate: float = 0.0
        self.eligible_loan_amount: float = 0.0
        self.emi: float = 0.0
        self.debt_to_income_ratio: float = 0.0
        self.status: str = "Pending"

        # Execute decision engine
        self._process_loan()

    def _process_loan(self) -> None:
        g
        if self.credit_score >= 750:
            self.interest_rate = 8.5
        elif self.credit_score >= 650:
            self.interest_rate = 11.0
        elif self.credit_score >= 600:
            self.interest_rate = 14.0
        else:
            self.interest_rate = 18.0

        
        multiplier = 30 if self.employment_type.strip().lower() == "salaried" else 25
        self.eligible_loan_amount = self.monthly_salary * multiplier

       
        monthly_rate = (self.interest_rate / 12) / 100
        self.emi = (self.requested_loan_amount * monthly_rate * math.pow(1 + monthly_rate, self.loan_tenure)) / \
                   (math.pow(1 + monthly_rate, self.loan_tenure) - 1)

       
        existing_monthly_obligation = self.existing_loan_amount * 0.02
        self.debt_to_income_ratio = (existing_monthly_obligation + self.emi) / self.monthly_salary

       
        if self.age < self.MIN_AGE or self.age > self.MAX_AGE:
            self.status = "Rejected: Outside eligible age limits"
        elif self.credit_score < 600:
            self.status = "Rejected: Poor credit score"
        elif self.existing_loan_amount > self.MAX_EXISTING_LOAN_THRESHOLD:
            self.status = "Rejected: Existing loan debt exceeds allowed threshold"
        elif self.requested_loan_amount > self.eligible_loan_amount:
            self.status = "Rejected: Requested loan exceeds maximum eligible amount"
        elif self.debt_to_income_ratio > self.MAX_DTI_THRESHOLD:
            self.status = "Rejected: High debt-to-income ratio"
        else:
            self.status = "Approved"
