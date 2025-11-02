<%@ taglib uri="https://jakarta.ee/taglibs/standard/core" prefix="c" %>
<html><body>
<h3>JSTL Example (requires JSTL lib in WEB-INF/lib)</h3>
<c:set var="items" value="${{'A','B','C'}}"/>
<ul><c:forEach var="it" items="${items}"><li>${it}</li></c:forEach></ul>
</body></html>
