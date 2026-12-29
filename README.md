# Head First Design Patterns 学习仓库

跟着《Head First Design Patterns》第 2 版（Eric Freeman、Elisabeth Robson）学设计模式的练习仓库。

仓库里的练习是另外编写的，**不包含书中的原文、插图或配套代码**。配套代码需按下面的步骤自行下载到本地。请自行购买原书；本仓库与作者及 O'Reilly 无关。

## 环境

需要 JDK 21。在 IDEA 里打开项目根目录的 `pom.xml`（Maven 项目）即可；下面的脚本只用 `javac`，不依赖 Maven。

## 书的配套代码

来自作者的仓库 [bethrobson/Head-First-Design-Patterns](https://github.com/bethrobson/Head-First-Design-Patterns)。它没有开源许可证，所以放在被 git 忽略的 `book/` 目录里，不提交到本仓库。新电脑上执行一次：

```powershell
git clone https://github.com/bethrobson/Head-First-Design-Patterns.git book
```

代码在 `book/src/headfirst/designpatterns/` 下，按模式分目录。

## 运行

Windows PowerShell：

```powershell
.\run.ps1 book strategy.MiniDuckSimulator   # 运行书里的某个类
.\run.ps1 check 01                          # 检查第 1 章练习
```

macOS / Linux：`./run.sh book strategy.MiniDuckSimulator`、`./run.sh check 01`

练习还没写的时候，`check` 会抛 `UnsupportedOperationException: TODO`，这是正常的起点。

## 怎么学

### 每章的节奏（分 2～3 次，共约 3～4 小时）

1. **先想后读**：看 `Exercise.java` 开头的题目，花 10 分钟按直觉写个方案，记下哪里别扭。
2. **读书**：书里的提问和小练习动笔做，这本书的设计就是靠互动记忆。
3. **看示例**：读 `book/` 里对应模式的代码，跑一遍，改一处再跑，确认自己知道为什么。
4. **做练习**：合上书实现 `Exercise.java`，直到 `check` 全部 `ok`。
5. **写笔记**：复制 `notes/TEMPLATE.md` 为 `notes/chNN.md`，用自己的话写。
6. **复习**：第 1、7、30 天各一次：不看代码，说出它解决什么问题、画出结构。
7. **提交**：一章一个 commit，例如 `ch01: strategy done`。

检查程序只看行为，不看你用没用模式。通过后要自问：**再加一种需求，需要改几个旧文件？**

### 进度和建议顺序

按书的顺序读即可，后面的章节会用到前面的模式。每周 2 章，约 7 周读完。

| 周 | 章 | 模式 | 代码 | 读完 | 练习通过 |
|---|---|---|---|---|---|
| 1 | 1 | 策略 Strategy | `ch01_strategy` | [ ] | [ ] |
| 1 | 2 | 观察者 Observer | `ch02_observer` | [ ] | [ ] |
| 2 | 3 | 装饰者 Decorator | `ch03_decorator` | [ ] | [ ] |
| 2 | 4 | 工厂方法 / 抽象工厂 Factory | `ch04_factory` | [ ] | [ ] |
| 3 | 5 | 单例 Singleton | `ch05_singleton` | [ ] | [ ] |
| 3 | 6 | 命令 Command | `ch06_command` | [ ] | [ ] |
| 4 | 7 | 适配器 / 外观 Adapter, Facade | `ch07_adapter_facade` | [ ] | [ ] |
| 4 | 8 | 模板方法 Template Method | `ch08_template_method` | [ ] | [ ] |
| 5 | 9 | 迭代器 / 组合 Iterator, Composite | `ch09_iterator_composite` | [ ] | [ ] |
| 5 | 10 | 状态 State | `ch10_state` | [ ] | [ ] |
| 6 | 11 | 代理 Proxy | `ch11_proxy` | [ ] | [ ] |
| 6 | 12 | 复合模式 MVC | `ch12_compound_mvc` | [ ] | [ ] |
| 7 | 13–14 | 实战中的模式、其他模式 | `notes/leftover-patterns.md` | [ ] | — |

### 容易混的几组，学完一起对比

- 策略 vs 状态：谁来决定换实现？调用方，还是对象自己？
- 装饰者 vs 代理 vs 适配器：都是“包一层”，目的分别是什么？接口变不变？
- 工厂方法 vs 模板方法：都靠子类覆盖，覆盖的是什么？
- 适配器 vs 外观：转换接口，还是简化接口？

### 学完之后

找一个自己的项目，挑一处常改的代码，判断要不要引入模式。答案是“不需要”也算学会了。
