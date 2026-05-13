import axios from 'axios';
const Sixaxios=axios.create({
    baseURL: 'http://localhost:8080',
    withCredentials: true,
})

export default Sixaxios;