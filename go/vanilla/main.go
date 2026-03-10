package main
import ("encoding/json";"net/http")
func main(){
http.HandleFunc("/todos",func(w http.ResponseWriter,r *http.Request){json.NewEncoder(w).Encode([]map[string]any{{"id":1,"title":"Learn vanilla Go"}})})
http.ListenAndServe(":8000",nil)
}
