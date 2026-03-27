# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Project Overview

APS-LH (硫化排程系统) is a vulcanization scheduling system for manufacturing execution. It's a multi-module Maven project implementing complex scheduling algorithms for tire vulcanization machines.

**Domain**: Manufacturing APS (Advanced Planning and Scheduling) for vulcanization production lines.

## Build Commands

```bash
# Compile all modules
mvn clean compile

# Compile without running tests
mvn clean compile -DskipTests

# Run tests
mvn test

# Package (creates JAR)
mvn clean package -DskipTests

# Install to local repository
mvn clean install -DskipTests

# Format code (if google-java-format plugin configured)
mvn spotless:apply
```

## Module Structure

```
aps-lh-parent-cc1/
├── aps-lh-api/          # API module - DTOs, VO, interfaces for external integration
│   └── src/main/java/com/zlt/aps/lh/api/
├── aps-lh/              # Service module - main business logic
│   └── src/main/java/com/zlt/aps/lh/
│       ├── controller/  # REST controllers
│       ├── service/     # Service interfaces (IXxxService)
│       ├── service/impl/# Service implementations
│       ├── mapper/      # MyBatis mappers
│       ├── handle/      # Business handlers
│       └── engine/      # Scheduling engine core algorithms
└── doc/                 # Documentation and requirements
```

## Tech Stack

- **Java 8** (maven.compiler.source/target=8)
- **Spring Boot** with **ruoyi/zlt** framework
- **MyBatis-Plus** for ORM
- **Swagger** for API documentation
- **Lombok** for boilerplate reduction

## Coding Standards

### Package Naming

Company package format: `com.zlt.<project>.<module>`

| Package Type | Naming Convention | Example |
|-------------|-------------------|---------|
| Entity classes | `com.zlt.aps.lh.api.domain` | `TScheduleResult` |
| VO | `com.zlt.aps.lh.api.vo` | `ScheduleResultVo` |
| Enum | `com.zlt.aps.lh.api.enum` | `MachineStatusEnum` |
| Mapper | `com.zlt.aps.lh.mapper` | `ScheduleResultMapper` |
| Service | `com.zlt.aps.lh.service` | `IScheduleResultService` |
| Controller | `com.zlt.aps.lh.controller` | `ScheduleController` |

### Class Naming

- **Entity classes**: `T` prefix + PascalCase (e.g., `TScheduleResult`, `TLhMachineInfo`)
- **VO**: PascalCase + `Vo` suffix (e.g., `MachineInfoVo`)
- **Service**: `I` prefix + PascalCase + `Service` (e.g., `IScheduleResultService`)
- **Enum**: PascalCase + `Enum` suffix (e.g., `RowStateEnum`)

### Method Prefixes

| Prefix | Purpose | Return |
|--------|---------|--------|
| `get`/`select` | Retrieve data | Entity or collection |
| `save`/`insert` | Create new record | Saved entity |
| `update` | Modify record | Updated entity |
| `delete`/`remove` | Remove record | Boolean (success/failure) |
| `is`/`has`/`can` | Boolean checks | Boolean |

### Mandatory Rules

1. **Use `@Slf4j` for logging** - Never use `System.out.println()` or `System.err.println()`
2. **Use transactions for DB operations** - Add `@Transactional` on service methods
3. **Use batch operations** - Prefer `insertBatchData()`, `updateBatchData()` for bulk DB operations
4. **No IN queries directly** - Use `executeSelectIn()` from BaseService
5. **Use framework services** - Prefer zlt-common/ruoyi-common utilities over custom implementations
6. **Swagger annotations** - Controllers must use `@Api` and `@ApiOperation`

### Internationalization

User-facing messages must use i18n:
```java
// Correct
String message = I18nUtil.getMessage("api.schedule.success");

// Wrong
return "排程成功";
```

## Scheduling Engine Architecture

The core scheduling flow consists of 6 sequential modules:

1. **S4.1 Pre-validation & Data Cleanup** - Prevent duplicate scheduling, clean historical data
2. **S4.2 Base Data Initialization** - Load and validate required master data
3. **S4.3 Schedule Adjustment & SKU Collection** - Adjust previous day's output, categorize SKUs
4. **S4.4 Continue SKU Scheduling** - Handle ongoing production SKUs
5. **S4.5 New SKU Scheduling** - Schedule new production with mold change balancing
6. **S4.6 Result Validation & Publishing** - Generate mold alternation plan, save results

Key constraints handled by the engine:
- Mold change count limits: Morning shift ≤8, Afternoon ≤7, Total ≤15
- First inspection balancing across shifts
- Machine maintenance/cleaning schedule conflicts
- Embryo inventory matching

## Key Entity Tables

| Table | Entity | Purpose |
|-------|--------|---------|
| `T_LH_SCHEDULE_RESULT` | Schedule result | Main scheduling output |
| `T_LH_MACHINE_INFO` | Machine info | Vulcanization machine master data |
| `T_LH_MOULD_CHANGE_PLAN` | Mold change plan | Alternation schedule |
| `T_MDM_SKU_LH_CAPACITY` | SKU capacity | Daily vulcanization capacity per SKU |
| `T_MDM_SKU_MOULD_REL` | SKU-Mold relation | Mapping between SKU and molds |

## Documentation

- `doc/Java编程规范-代码规范.md` - Full Java coding standards (Chinese)
- `doc/硫化排程流程梳理.md` - Scheduling workflow overview
- `doc/硫化排程实体类.txt` - Entity class definitions
- `doc/硫化排程流程图/` - Process flow diagrams (PNG)


## 沟通方式
- 中文沟通
- 需求模糊时先提问澄清，不要猜
- 回答简洁直接，不要过渡解释
- 发现更优路径是主动建议，不只按指令做


