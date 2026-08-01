   165	
   166	@Composable
   167	fun CategoryProductCard(
   168	    id: String,
   169	    title: String,
   170	    price: String,
   171	    oldPrice: String?,
   172	    imageRes: Int,
   173	    discount: String?,
   174	    rating: Float,
   175	    soldCount: Int,
   176	    onNavigateToProduct: (String) -> Unit,
   177	    modifier: Modifier = Modifier
   178	) {
   179	    Column(
   180	        modifier = modifier
   181	            .background(Color.White, RoundedCornerShape(8.dp))
   182	            .border(1.dp, Color.LightGray.copy(alpha = 0.3f), RoundedCornerShape(8.dp))
   183	            .clip(RoundedCornerShape(8.dp))
   184	            .cleanClickable { onNavigateToProduct(id) }
   185	    ) {
   186	        Box(
   187	            modifier = Modifier
   188	                .fillMaxWidth()
   189	                .aspectRatio(1f)
   190	                .background(Color(0xFFF5F5F5))
   191	        ) {
   192	            androidx.compose.foundation.Image(
   193	                painter = androidx.compose.ui.res.painterResource(id = imageRes),
   194	                contentDescription = title,
   195	                modifier = Modifier.fillMaxSize(),
   196	                contentScale = androidx.compose.ui.layout.ContentScale.Crop
   197	            )
   198	            // Discount Badge
   199	            if (discount != null) {
   200	                Box(
   201	                    modifier = Modifier
   202	                        .padding(8.dp)
   203	                        .background(Color(0xFFFFEB3B), RoundedCornerShape(4.dp))
   204	                        .padding(horizontal = 6.dp, vertical = 2.dp)
   205	                        .align(Alignment.TopStart)
   206	                ) {
   207	                    Text(
   208	                        text = discount,
   209	                        fontSize = 10.sp,
   210	                        fontWeight = FontWeight.Bold,
   211	                        color = Color.Black
   212	                    )
   213	                }
   214	            }
   215	            // Favorite Button
   216	            Box(
   217	                modifier = Modifier
   218	                    .padding(8.dp)
   219	                    .size(24.dp)
   220	                    .background(Color.White.copy(alpha = 0.8f), CircleShape)
   221	                    .align(Alignment.TopEnd),
   222	                contentAlignment = Alignment.Center
   223	            ) {
   224	                Icon(
   225	                    imageVector = Icons.Outlined.FavoriteBorder,
   226	                    contentDescription = "Favorite",
   227	                    tint = Color.Gray,
   228	                    modifier = Modifier.size(14.dp)
   229	                )
   230	            }
   231	        }
   232	        
   233	        Column(
   234	            modifier = Modifier.padding(8.dp)
   235	        ) {
   236	            Text(
   237	                text = title,
   238	                fontSize = 12.sp,
   239	                color = Color.Black,
   240	                maxLines = 2,
   241	                overflow = androidx.compose.ui.text.style.TextOverflow.Ellipsis,
   242	                lineHeight = 16.sp,
   243	                modifier = Modifier.height(32.dp)
   244	            )
   245	            Spacer(modifier = Modifier.height(4.dp))
   246	            Row(verticalAlignment = Alignment.CenterVertically) {
   247	                Icon(
   248	                    imageVector = Icons.Filled.Star,
   249	                    contentDescription = "Rating",
   250	                    tint = Color(0xFFFFC107),
   251	                    modifier = Modifier.size(10.dp)
   252	                )
   253	                Spacer(modifier = Modifier.width(2.dp))
   254	                Text(
   255	                    text = "$rating",
   256	                    fontSize = 10.sp,
   257	                    color = Color.Gray
   258	                )
   259	                Spacer(modifier = Modifier.width(4.dp))
   260	                Text(
   261	                    text = "• $soldCount sold",
   262	                    fontSize = 10.sp,
   263	                    color = Color.Gray
   264	                )
   265	            }
   266	            Spacer(modifier = Modifier.height(4.dp))
   267	            Row(verticalAlignment = Alignment.CenterVertically) {
   268	                Text(
   269	                    text = price,
   270	                    fontSize = 14.sp,
   271	                    fontWeight = FontWeight.Bold,
   272	                    color = Color(0xFF10B981)
   273	                )
   274	                if (oldPrice != null) {
   275	                    Spacer(modifier = Modifier.width(4.dp))
   276	                    Text(
   277	                        text = oldPrice,
   278	                        fontSize = 10.sp,
   279	                        color = Color.Gray,
   280	                        textDecoration = androidx.compose.ui.text.style.TextDecoration.LineThrough
   281	                    )
   282	                }
   283	            }
   284	            Spacer(modifier = Modifier.height(8.dp))
   285	            Button(
   286	                onClick = { /* Add to Cart */ },
   287	                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF10B981)),
   288	                shape = RoundedCornerShape(4.dp),
   289	                contentPadding = PaddingValues(0.dp),
   290	                modifier = Modifier.fillMaxWidth().height(28.dp)
   291	            ) {
   292	                Text("Add To Cart", fontSize = 11.sp, fontWeight = FontWeight.Bold)
   293	            }
   294	        }
   295	    }
   296	}
