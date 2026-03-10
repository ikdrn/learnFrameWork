package main
import "github.com/gin-gonic/gin"
func main(){r:=gin.Default();r.GET("/todos",func(c *gin.Context){c.JSON(200,[]gin.H{{"id":1,"title":"Learn Gin"}})});r.Run(":8000")}
