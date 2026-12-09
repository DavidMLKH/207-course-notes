# Written exercise answers

## Chapter 3: UML <-> Java

### Question 1: from UML to Java

```java
abstract class Account {
    protected double balance;

    public Account(double balance) {
        this.balance = balance;
    }

    public void deposit(double amount) {
        // ...
    }

    public abstract boolean withdraw(double amount);
}

interface InterestBearing {
    void addInterest();
}

class ChequingAccount extends Account {
    private double overdraftLimit;

    public ChequingAccount(double balance) {
        super(balance);
    }

    public boolean withdraw(double amount) {
        // ...
    }
}

class SavingsAccount extends Account implements InterestBearing {
    private double rate;

    public SavingsAccount(double balance) {
        super(balance);
    }

    public boolean withdraw(double amount) {
        // ...
    }

    public void addInterest() {
        // ...
    }
}
```

`extends` is the solid line with a hollow triangle, `implements` is the dashed
line. `Account` has no no-argument constructor, so each subclass calls
`super(balance)`.

### Question 2: from Java to UML

See [vehicles-uml-starter.puml](../plantuml/exercises/vehicles-uml-starter.puml).
`ElectricCar` extends `Car`, which extends `Vehicle` (solid generalization
arrows). `ElectricCar` also implements `Chargeable` (dashed realization arrow).
`Vehicle` and its `maxSpeed` method are abstract.

## Chapter 8: Noun-verb analysis and walk-through

### Question 1: Noun-verb analysis

**1. Nouns.**

| Noun | Decision |
|------|----------|
| library | Rejected: it is the whole system, not a class we model |
| member | Class `Member` |
| item | Class `Item` |
| title | Rejected: attribute of `Item` |
| catalogue number | Rejected: attribute of `Item` |
| book | Class `Book` |
| DVD | Class `DVD` |
| week / loan period | Rejected: a value (an `int`), returned by `getLoanPeriodWeeks()` |
| reference-only item | Class `ReferenceItem` |
| member number | Rejected: attribute of `Member` |
| hold | Class `Hold` |
| librarian | Class `Librarian` |
| catalogue | Class `Catalogue`, because items are added to it |
| late fee | Rejected: attribute of `Member` |

**2. Verbs and responsibilities.**

| Verb phrase | Responsible class |
|-------------|-------------------|
| borrow an item | `Borrowable` items (`checkOut`) |
| log in with a member number | `Member` (`login`) |
| place a hold | `Member` (`placeHold`), which creates a `Hold` |
| add a new item to the catalogue | `Librarian`, which calls `Catalogue.addItem` |
| waive a late fee | `Librarian`, which calls `Member.clearLateFee` |

**3. Inheritance and interfaces.**

- `Book`, `DVD` and `ReferenceItem` extend an abstract `Item`, which holds the
  title and catalogue number.
- Borrowing is an operation that only some items support, so it goes in an
  interface `Borrowable`, implemented by `Book` and `DVD`. `ReferenceItem` does
  not implement it, so `borrow` cannot be called on it at all.
- `Book` and `DVD` only differ in the loan period. They are still separate
  classes here because the specification names them as different kinds of item,
  but each is just one method (`getLoanPeriodWeeks`). A single `BorrowableItem`
  class with a `loanPeriodWeeks` field would also work.
- `Member` and `Librarian` are both people the library knows about, so they
  share an abstract `Person` (with a name).

**4. Diagram.** See
[library-uml-starter.puml](../plantuml/exercises/library-uml-starter.puml).

### Question 2: Scenario walk-through

Scenario: a member places a hold on an item that is currently on loan.

1. The `Member` calls `placeHold(item)`.
2. The `Member` must check that the item is on loan. Gap: `Item` has no way to
   say that. Added `isOnLoan()` to `Borrowable`. This also means holds only make
   sense for borrowable items.
3. The `Member` creates a `Hold(member, item)`.
4. The `Hold` has to be remembered somewhere. Gap: nothing stores it. Added a
   collection of `Hold` to `Item`, so the item can tell who is waiting when it is
   checked in.
5. Restart the scenario. All steps now have a class responsible and the walk
   goes through without further changes.

**Which class knows whether an item is currently on loan?**

- *The item (`Borrowable`)* keeps a `borrower` field, which is null when the
  item is not on loan. Easy: `isOnLoan()` is a single check and the item can
  enforce that it is never lent twice. Awkward: the item now holds member
  information and there is no history of past loans.
- *A separate `Loan` class (or a `Library` class holding all loans)* records
  each loan with its member and due date. Easy: it gives a loan history and due
  dates for late fees. Awkward: answering `isOnLoan()` means searching the
  loans, and the item can no longer protect itself from being lent twice.

I picked the item, since holds are also stored on it and the specification has
no need for loan history.
