# Trip Itinerary & Split-Budget Planner
Requires Java 8 or newer to run. Build with JDK 9 or newer and target Java 8 so the compiled classes also work on older runtimes. From this folder:

```sh
mkdir -p out
javac --release 8 -d out src/*.java tests/*.java
java -cp out Main
java -cp out PlannerTest
```
If you are building with JDK 8 itself, omit `--release 8`.

Choose 1 to create a trip, 2 to add activities, 3 to display costs, 4 to exit. Shared costs are entered for the entire group; individual costs are entered for one traveller. All amounts are INR. Equal split is an estimate rounded to two decimals. One trip is held in memory; creating another replaces it, and exiting loses data.
# TripManagement-Jax
