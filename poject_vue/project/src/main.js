import Vue from "vue";
import App from "./App.vue";

Vue.config.productionTip = false;

import vueRouter from "vue-router";
Vue.use(vueRouter);

import Login from "./views/Login.vue";
import Home from "./views/Home.vue";
import Student from "./views/Student.vue";
import Teacher from "./views/Teacher.vue";
import Parent from "./views/Parent.vue";

const routes = [
  { path: "/", redirect: "/login" },
  { path: "/login", component: Login },
  { path: "/home", component: Home },
  { path: "/student", component: Student },
  { path: "/teacher", component: Teacher },
  { path: "/parent", component: Parent },
  { path: "/grade", component: Grade },
  { path: "/attendance", component: Attendance },
  { path: "/homework", component: Homework },
];

const router = new vueRouter({
  routes,
});

//引入element-ui

import ElementUI from "element-ui";
import "element-ui/lib/theme-chalk/index.css";
Vue.use(ElementUI);

import axios from "axios";
import Grade from "@/views/Grade.vue";
import Attendance from "@/views/Attendance.vue";
import Homework from "@/views/Homework.vue";
Vue.prototype.$axios = axios;

new Vue({
  router,
  axios,
  render: (h) => h(App),
}).$mount("#app");
