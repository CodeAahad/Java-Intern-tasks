# Problem Name
Inventory with Collections

## Problem Information

- Platform : Internship
- Difficulty : Easy
- Topic : OOP, Collections API, HashMap, ArrayList and Comparator
- Problem Link : N/A
- Date Solved : 24th December 2026

## Problem Statement

Build an inventory that stores items in a Map and can be sorted and filtered.

- HashMap keyed by item code.
- Sort items by name, price or quantity.
- Generate a low-stock report.

### Example 1

## Input:

| Item Code | Name        | Price | Quantity |
|-----------|-------------|------:|---------:|
| I101      | Keyboard    |   800 |       10 |
| I102      | Mouse       |   400 |        3 |
| I103      | Monitor     |  9000 |        2 |
| I104      | Headphones  |  1200 |        8 |

- Low Stock Threshold : 5

## Output:


Sorted by Name:
I104 | Headphones | Price: 1200.0 | Quantity: 8
I101 | Keyboard | Price: 800.0 | Quantity: 10
I103 | Monitor | Price: 9000.0 | Quantity: 2
I102 | Mouse | Price: 400.0 | Quantity: 3

Sorted by Price:
I102 | Mouse | Price: 400.0 | Quantity: 3
I101 | Keyboard | Price: 800.0 | Quantity: 10
I104 | Headphones | Price: 1200.0 | Quantity: 8
I103 | Monitor | Price: 9000.0 | Quantity: 2

Sorted by Quantity:
I103 | Monitor | Price: 9000.0 | Quantity: 2
I102 | Mouse | Price: 400.0 | Quantity: 3
I104 | Headphones | Price: 1200.0 | Quantity: 8
I101 | Keyboard | Price: 800.0 | Quantity: 10

Low Stock Report:
I103 | Monitor | Price: 9000.0 | Quantity: 2
I102 | Mouse | Price: 400.0 | Quantity: 3


## Explanation:

The inventory stores four items in a HashMap using their item codes as keys.
The items are converted into an ArrayList and sorted using Comparator based on their name, price and quantity in ascending order.
The low-stock report displays items whose quantity is less than 5. Therefore, Monitor and Mouse are included in the report.
The order of items in the low-stock report may vary because HashMap does not guarantee iteration order.

## Constraints

- Each item should have a unique item code.
- Item price and quantity should be non-negative.
- Items must be stored using a HashMap.
- Sorting must be performed in ascending order.
- Items with a quantity less than 5 are considered low stock.

## Approach

- Use an Item class to store item code, name, price and quantity.
- Use a constructor to initialize item details.
- Use a HashMap to store items with their item codes as keys.
- Use an ArrayList to store the values retrieved from the HashMap for sorting.
- Use Comparator and lambda expressions to sort items by name, price and quantity.
- Use a conditional statement to identify low-stock items.
- Use an enhanced for-loop to display inventory items.

## Algorithm

1. Create an Item class with item code, name, price and quantity.
2. Create a HashMap to store inventory items.
3. Add items to the HashMap using their item codes as keys.
4. Retrieve all items from the HashMap.
5. Convert the retrieved items into an ArrayList.
6. Sort the items by name using Comparator.
7. Sort the items by price using Comparator.
8. Sort the items by quantity using Comparator.
9. Traverse the inventory and check whether each item's quantity is less than 5.
10. Display the sorted items and low-stock report.

## Java Solution

- [View Java Implementation](Item.java)
- [View Java Implementation](Inventory.java)

## Complexity Analysis

- **Time Complexity: O(n log n)**
- **Space Complexity: O(n)**

### Explanation

- Time: Sorting n inventory items requires O(n log n) time, while generating the low-stock report requires O(n) time.
- Space: The HashMap stores n inventory items, and the ArrayList requires O(n) additional space for sorting.

## Edge Cases

| Input                           | Expected Output                       | Reason                            |
|---------------------------------|---------------------------------------|-----------------------------------|
| Empty inventory                 | No items displayed                    | Inventory contains no items       |
| Quantity equal to 0             | Included in low-stock report          | Item is out of stock              |
| Quantity equal to 5             | Excluded from low-stock report        | Quantity meets the threshold      |
| Duplicate item code             | Existing item is replaced             | HashMap stores unique keys        |
| Items with the same price       | Both items are displayed              | Sorting supports equal values     |
| All items have sufficient stock | Empty low-stock report                | No item is below the threshold    |
| All items have low stock        | All items are displayed in the report | Every item is below the threshold |
