# Challenges

Throughout our project, we encountered a range of challenges. Some were minor, such as typographical errors or small configuration missteps, which, while straightforward to resolve, still consumed valuable time. However, we also faced more substantial technical challenges, particularly with integrating Spring Boot and managing cross-platform compatibility, both of which required deeper investigation and problem-solving. Developing a project across different operating systems introduced additional complexities, especially when working with configuration files and dependencies. Thanks to effective collaboration, we encountered few teamwork issues and were able to focus on overcoming the more technical obstacles. 
 

## Challenge 1 - Cross-Platform Compatibility

One of our biggest challenges was running the project seamlessly on both macOS and Windows. This issue surfaced early in the project, as inconsistencies between operating systems led to unexpected errors and delays. For example, differences in path structures and file handling between macOS and Windows caused configuration files like pom.xml to behave differently depending on the environment.

### Actions Taken

To address these issues, we initially focused on pair-coding sessions, ensuring both team members worked in the same environment and could detect OS-specific errors more quickly. Additionally, we standardized certain project configurations to reduce dependency on system-specific paths. Wherever possible, we used environment variables instead of hardcoded paths, making the project more adaptable across platforms. This also included updating configurations, such as Maven, to ensure compatibility with macOS.

### Key Takeaways

From this challenge, we learned the importance of testing early and frequently across multiple operating systems. We also recognized the value of clear and consistent communication throughout the process, which helped ensure smooth project execution and alignment in coding practices. This experience reinforced the broader industry practice of standardizing development environments, as many large development teams often use a single type of environment to reduce compatibility issues.

## Challenge 2 - Integrating New Features with Legacy Code and Dependencies

Another major challenge was updating the existing code while adapting new features. As we progressed, we often needed to refactor code and adjust configurations, especially in the pom.xml file, to align with new functionality. This included integrating Spring Boot, which required updating dependencies and reconfiguring settings that sometimes conflicted with previous releases.

### Actions Taken

To manage these changes effectively, we carefully documented each modification across different files. We also reviewed earlier commits to understand the context of past changes, which allowed us to make more informed updates. This approach provided a clearer view of the project’s history and dependencies.

### Key Takeaways

This challenge underscored the importance of maintaining detailed and consistent commit messages. Good commit messages proved essential for tracking changes and understanding the rationale behind each update. Additionally, we linked sub-tasks to main issues, which helped us maintain an organized and structured view of changes, making it easier to navigate complex updates over time.
