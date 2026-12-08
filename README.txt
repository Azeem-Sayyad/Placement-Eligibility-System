RUN
1. Start MySQL Server.
2. Unzip. Eclipse > File > Import > Maven > Existing Maven Projects > select the placement-system folder (the one with pom.xml).
3. Set your MySQL password in src/main/resources/application.properties.
4. Wait for Maven to download dependencies (Alt+F5 to update if errors show).
5. Right-click PlacementApplication.java > Run As > Java Application.
6. Open http://localhost:8080  (internet needed: React loads from a CDN)

FLOW
Check button -> EligibilityService.evaluate() throws NotEligibleException
-> EligibilityAspect (@AfterThrowing) -> NotificationService saves and logs it
-> GlobalExceptionHandler returns HTTP 422 to the UI.
