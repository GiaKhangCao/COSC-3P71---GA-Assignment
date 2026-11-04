# GA Assignment – Vigenère Cipher Decryption with a Genetic Algorithm

COSC 3P71 – Assignment

This program uses a genetic algorithm (GA) to find the key of a Vigenère-encrypted
text. All GA settings are read from a `.properties` file, so you can change
parameters **without recompiling**.

---

## Requirements

- **Java JDK 11 or newer** (`javac` and `java` must be on your `PATH`). Tested with JDK 25.
- No external libraries.

Check your installation:

```bash
java -version
javac -version
```

---

## Project Structure

```
GA Assignment/
├── params.properties          # GA parameters (edit this to change settings)
├── src/
│   ├── App.java               # Entry point (main method)
│   ├── data/
│   │   ├── Data1.txt          # Cipher text 1 (key length 26)
│   │   └── Data2.txt          # Cipher text 2 (key length 40)
│   ├── decryptga/
│   │   └── Evaluation.java    # Course-provided fitness function (unmodified)
│   └── ga/
│       ├── GAParameters.java  # Loads params.properties
│       ├── GeneticAlgorithm.java
│       ├── Chromosome.java, Selection.java, PopulationInitializer.java, ...
│       ├── crossover/         # UniformCrossover (UX), TwoPointCrossover (2PX)
│       └── mutation/          # Mutation operator
├── results/                   # CSV output (created automatically)
└── Analyze.ipynb              # Optional: charts and statistical analysis of results
```

---

## Compiling

Run all commands from the **project root folder** (the folder containing
`params.properties`), because the data file and output paths are relative to it.

**Windows (PowerShell):**

```powershell
javac -d bin (Get-ChildItem -Recurse src -Filter *.java).FullName
```

**Windows (Command Prompt):**

```cmd
dir /s /b src\*.java > sources.txt
javac -d bin @sources.txt
```

**macOS / Linux / Git Bash:**

```bash
javac -d bin $(find src -name "*.java")
```

This puts the compiled `.class` files in the `bin/` folder.

> **Using VS Code:** the project is already set up (`src` is the source folder and
> `bin` is the output folder). Open `src/App.java` and click **Run** above `main`.
> The working directory must be the project root.

---

## Running

```bash
java -cp bin App
```

By default the program reads `params.properties` from the current folder. To use a
different parameter file, pass its path as the first argument:

```bash
java -cp bin App myExperiment.properties
```

This makes it easy to keep several configurations side by side (for example
`data1_ux.properties`, `data2_2px.properties`) and run each one without editing
the main file.

### What the program does

For **each seed** listed in the parameter file, the program runs the GA once and
prints the best fitness, the best key found, and the decrypted text:

```
src/data/Data1.txt Running with: UX Crossover Rate: 1.0 Mutation Rate: 0.1
seed 1  best=0.09156  key=ghisisasupersecurepasspord
  decrypted: ...
seed 2  best=0.08400  key=thisisasucersecurepassqord
  decrypted: ...
```

Lower fitness is better.

---

## Changing Parameters

Open `params.properties` in any text editor, change the values, save, and run the
program again. **You do not need to recompile.**

Example `params.properties`:

```properties
dataFile=src/data/Data2.txt
chromosomeLength=40
populationSize=200
maxGenerations=500
crossoverRate=1
mutationRate=0.3
selectionSize=3
eliteCount=3
crossoverType=2PX
seeds=1,2,3,4,5
outputDir=results
runLabel=exp
```

### Parameter reference

All parameters are **required**. The program stops with an error message if one is
missing or has an invalid value.

| Parameter          | Type              | Description                                                                                         | Example              |
|--------------------|-------------------|-----------------------------------------------------------------------------------------------------|----------------------|
| `dataFile`         | path              | Cipher text file to decrypt, relative to the project root.                                          | `src/data/Data1.txt` |
| `chromosomeLength` | integer           | Length of the key (number of genes). Use **26** for `Data1.txt` and **40** for `Data2.txt`.         | `26`                 |
| `populationSize`   | integer           | Number of chromosomes in each generation.                                                           | `200`                |
| `maxGenerations`   | integer           | Number of generations per run.                                                                      | `500`                |
| `crossoverRate`    | decimal 0.0 – 1.0 | Chance that two selected parents are crossed over (otherwise they are copied unchanged).            | `0.9`                |
| `mutationRate`     | decimal 0.0 – 1.0 | Chance that each child is mutated.                                                                  | `0.1`                |
| `selectionSize`    | integer           | Tournament size (k) for tournament selection.                                                       | `3`                  |
| `eliteCount`       | integer           | Number of best chromosomes copied unchanged into the next generation (elitism). Use `0` to disable. | `3`                  |
| `crossoverType`    | `UX` or `2PX`     | `UX` = Uniform Crossover, `2PX` = Two-Point Crossover (not case-sensitive).                         | `UX`                 |
| `seeds`            | comma-separated   | Random seeds. The GA runs once per seed, and results are reproducible for the same seed.            | `1,2,3,4,5`          |
| `outputDir`        | path              | Root folder for the CSV output.                                                                     | `results`            |
| `runLabel`         | text              | Prefix added to every output file name.                                                             | `exp`                |

### Common changes

**Switch to Data1:**

```properties
dataFile=src/data/Data1.txt
chromosomeLength=26
```

**Use Uniform Crossover with 90% crossover and 10% mutation:**

```properties
crossoverType=UX
crossoverRate=0.9
mutationRate=0.1
```

**Run more trials:**

```properties
seeds=1,2,3,4,5,6,7,8,9,10
```

---

## Output Files

Results are written as CSV files to a separate folder for each data file, crossover
type and rate combination:

```
<outputDir>/<DataName>/<crossoverType>/cx<crossoverRate>_mut<mutationRate>/
```

For example, `results/Data1/UX/cx0.9_mut0.1/`. Each folder contains:

| File                                  | Contents                                                                  |
|---------------------------------------|---------------------------------------------------------------------------|
| `<runLabel>_<Crossover Name>_seed<N>.csv` | Statistics for every generation of one run (one file per seed).        |
| `<runLabel>_<crossoverType>_averaged.csv` | `generation,meanBestFitness,meanAverageFitness`, averaged over all seeds. |
| `<runLabel>_<crossoverType>_final.csv`    | `seed,bestFitness,bestKey`: the final best result for each seed.         |

> Running the same configuration again **overwrites** the files in that folder.
> Change `runLabel` or `outputDir` if you want to keep earlier results.

---

## Analysis (optional)

`Analyze.ipynb` reads the CSV files in `results/` and creates the convergence
graphs, summary tables and significance tests. To use it, open the
notebook in Jupyter or VS Code with a Python environment that has `pandas`,
`matplotlib` and `scipy` installed, then run all cells.
