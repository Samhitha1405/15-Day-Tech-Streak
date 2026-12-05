import math


def add_expense(expenses):
    """Prompt for and store an expense with a non-empty name and positive amount."""
    name = input("Expense name: ").strip()
    if not name:
        print("Expense name cannot be empty.")
        return

    try:
        amount = float(input("Amount: ").strip())
    except ValueError:
        print("Amount must be a positive number.")
        return

    if amount <= 0:
        print("Amount must be a positive number.")
        return

    expenses.append({"name": name, "amount": amount})
    print("Expense added.")


def show_expenses(expenses):
    """Print each expense and the running total, or a message if none exist."""
    if not expenses:
        print("No expenses recorded yet.")
        return

    total = 0.0
    for expense in expenses:
        total += expense["amount"]
        print(f"{expense['name']}: ${expense['amount']:.2f} (running total: ${total:.2f})")


def split_bill():
    """Calculate and print each person's share of a positive bill."""
    try:
        amount = float(input("Bill amount: ").strip())
    except ValueError:
        print("Bill amount must be a positive number.")
        return

    if not math.isfinite(amount) or amount <= 0:
        print("Bill amount must be a positive number.")
        return

    try:
        people = int(input("Number of people: ").strip())
    except ValueError:
        print("Number of people must be a positive integer.")
        return

    if people <= 0:
        print("Number of people must be a positive integer.")
        return

    print(f"Each person pays: ${amount / people:.2f}")


def main():
    """Run the expense menu until the user chooses to quit."""
    expenses = []
    while True:
        print("\nExpense Tracker")
        print("1. Add an expense")
        print("2. Show expenses")
        print("3. Split a bill")
        print("4. Quit")
        choice = input("Choose an option (1-4): ").strip()

        if choice == "1":
            add_expense(expenses)
        elif choice == "2":
            show_expenses(expenses)
        elif choice == "3":
            split_bill()
        elif choice == "4":
            print("Goodbye!")
            return
        else:
            print("Invalid choice. Please choose an option from 1 to 4.")


if __name__ == "__main__":
    main()
