package com.example.paginationrecycleritem

import android.os.Bundle
import android.view.View
import android.widget.ProgressBar
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.android.volley.Request
import com.android.volley.toolbox.JsonArrayRequest
import com.android.volley.toolbox.Volley
import org.json.JSONException

class MainActivity : AppCompatActivity() {

    private lateinit var userRV: RecyclerView
    private lateinit var loadingPB: ProgressBar
    private lateinit var userAdapter: UserRVAdapter
    private var userList = ArrayList<UserModal>()

    private var page = 1
    private val limit = 10
    private var isLoading = false
    private var isLastPage = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        userRV = findViewById(R.id.idRVUsers)
        loadingPB = findViewById(R.id.idPBLoading)

        userAdapter = UserRVAdapter(userList, this)
        userRV.layoutManager = LinearLayoutManager(this)
        userRV.adapter = userAdapter


        getDataFromAPI(page)


        userRV.addOnScrollListener(object : RecyclerView.OnScrollListener() {
            override fun onScrolled(recyclerView: RecyclerView, dx: Int, dy: Int) {
                super.onScrolled(recyclerView, dx, dy)

                val layoutManager = recyclerView.layoutManager as LinearLayoutManager

                val visibleItemCount = layoutManager.childCount
                val totalItemCount = layoutManager.itemCount
                val firstVisibleItemPosition = layoutManager.findFirstVisibleItemPosition()

                if (!isLoading && !isLastPage) {

                    if ((visibleItemCount + firstVisibleItemPosition) >= totalItemCount
                        && firstVisibleItemPosition >= 0
                        && totalItemCount >= limit
                    ) {
                        page++
                        getDataFromAPI(page)
                    }
                }
            }
        })    }

    private fun getDataFromAPI(page: Int) {
        if (isLoading) return
        isLoading = true
        loadingPB.visibility = View.VISIBLE

        val url = "https://jsonplaceholder.typicode.com/posts?_page=$page&_limit=$limit"
        val queue = Volley.newRequestQueue(this)

        val request = JsonArrayRequest(Request.Method.GET, url, null,
            { response ->
                try {
                    if (response.length() == 0) {
                        isLastPage = true
                    } else {
                        val newUsers = ArrayList<UserModal>()
                        for (i in 0 until response.length()) {
                            val obj = response.getJSONObject(i)
                            newUsers.add(
                                UserModal(
                                    userId = obj.getInt("userId"),
                                    id = obj.getInt("id"),
                                    title = obj.getString("title"),
                                    body = obj.getString("body")
                                )
                            )
                        }
                        userAdapter.addData(newUsers)
                    }
                    isLoading = false
                    loadingPB.visibility = View.GONE
                } catch (e: JSONException) {
                    e.printStackTrace()
                    isLoading = false
                    loadingPB.visibility = View.GONE
                    Toast.makeText(this, "JSON parse error", Toast.LENGTH_SHORT).show()
                }
            },
            { error ->
                isLoading = false
                loadingPB.visibility = View.GONE
                Toast.makeText(this, "Failed to fetch data", Toast.LENGTH_SHORT).show()
            }
        )

        queue.add(request)
    }
}