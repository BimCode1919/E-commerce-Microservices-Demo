import axios from "../config/CustomAxios"; 

// Tên Service ID của Product Service trong API Gateway
const BASE_URL = 'product-service/products'; 

// Hàm tiện ích để trích xuất dữ liệu từ response của BE
// axios.response.data chứa toàn bộ body, và BE của bạn trả về { data: payload }
const extractData = (response) => {
    // Trả về data bên trong BaseResponse<T>
    return response.data.data; 
};

// Lấy danh sách sản phẩm có phân trang (Public)
// BE Endpoint: GET /products
export const getProducts = async (page = 0, size = 10) => {
    const response = await axios.get(BASE_URL, {
        params: { page, size }
    });
    // CHỈNH SỬA: Lấy mảng content từ đối tượng Page<ProductDTO>
    return extractData(response).content; 
};

// Tìm kiếm sản phẩm theo tên (Public)
// BE Endpoint: GET /products/search
export const searchProducts = async (name, page = 0, size = 10) => {
    const response = await axios.get(`${BASE_URL}/search`, {
        params: { name, page, size }
    });
    // CHỈNH SỬA: Lấy mảng content từ đối tượng Page<ProductDTO>
    return extractData(response).content;
};

// Lọc sản phẩm theo danh mục và khoảng giá (Public)
// BE Endpoint: GET /products/filter
export const filterProducts = async (category, minPrice, maxPrice, page = 0, size = 10) => {
    const response = await axios.get(`${BASE_URL}/filter`, {
        params: { category, minPrice, maxPrice, page, size }
    });
    // CHỈNH SỬA: Lấy mảng content từ đối tượng Page<ProductDTO>
    return extractData(response).content;
};

// Lấy chi tiết sản phẩm theo ID (Public)
// BE Endpoint: GET /products/{id}
export const getProductById = async (id) => {
    const response = await axios.get(`${BASE_URL}/${id}`);
    // Trả về ProductDTO
    return extractData(response);
};

// Tạo sản phẩm mới (Yêu cầu xác thực: SELLER)
// BE Endpoint: POST /products
export const createProduct = async (productData) => {
    // Axios tự động dùng header Content-Type: application/json
    const response = await axios.post(BASE_URL, productData);
    // Trả về ProductDTO
    return extractData(response);
};

// Cập nhật sản phẩm (Yêu cầu xác thực: SELLER)
// BE Endpoint: PUT /products/{id}
export const updateProduct = async (id, updatedData) => {
    const response = await axios.put(`${BASE_URL}/${id}`, updatedData);
    // Trả về ProductDTO
    return extractData(response);
};

// Xóa sản phẩm (Yêu cầu xác thực: SELLER)
// BE Endpoint: DELETE /products/{id}
export const deleteProduct = async (id) => {
    await axios.delete(`${BASE_URL}/${id}`);
    // BE trả về 200 OK mà không cần body
    return true; 
};
