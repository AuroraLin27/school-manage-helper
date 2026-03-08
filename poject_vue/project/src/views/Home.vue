<template>
  <el-container>
    <!-- width的宽度跟collapse一样动态控制 -->
    <el-aside width="collapse">
      <div class="logo" v-show="open">
        <h3><i class="el-icon-eleme"></i>家校通管理系统</h3>
      </div>
      <div class="logo" v-show="close">
        <h3><i class="el-icon-eleme"></i></h3>
      </div>
      <!-- :collapse="isCollapse"  class="el-menu-vertical" 动态控制导航菜单的收起与展开  router：让index作为 path 进行路由跳转 -->
      <el-menu
        default-active="$route.path"
        router
        :default-openeds="openeds"
        :collapse="isCollapse"
        class="el-menu-vertical"
      >
        <el-submenu index="1">
          <!-- 一级标题 -->
          <template slot="title">
            <i class="el-icon-s-tools"></i>
            <span slot="title">管理系统</span>
          </template>
          <!--  二级标题 -->
          <el-menu-item index="/teacher">
            <i class="el-icon-setting"></i>
            <span slot="title">教师管理</span>
          </el-menu-item>
          <el-menu-item index="/parent">
            <i class="el-icon-setting"></i>
            <span slot="title">家长管理</span>
          </el-menu-item>
          <el-menu-item index="/student">
            <i class="el-icon-setting"></i>
            <span slot="title">学生管理</span>
          </el-menu-item>
          <el-menu-item index="/grade">
            <i class="el-icon-setting"></i>
            <span slot="title">成绩管理</span>
          </el-menu-item>
          <el-menu-item index="/homework">
            <i class="el-icon-setting"></i>
            <span slot="title">作业管理</span>
          </el-menu-item>
          <el-menu-item index="/attendance">
            <i class="el-icon-setting"></i>
            <span slot="title">考勤管理</span>
          </el-menu-item>
        </el-submenu>
      </el-menu>
    </el-aside>
    <el-container>
      <el-header>
        <div class="trigger" @click="isShow">
          <!-- 点击展开收起导航和切换对应图标 -->
          <i class="el-icon-s-fold" v-show="open"></i>
          <i class="el-icon-s-unfold" v-show="close"></i>
        </div>
      </el-header>
      <el-main>
        <div class="block">
          <span class="demonstration"></span>
          <el-carousel height="300px">
            <el-carousel-item v-for="(image, index) in images" :key="index">
              <img
                :src="image.src"
                v-bind:alt="'Image ' + index"
                class="carousel-image"
              />
            </el-carousel-item>
          </el-carousel>
        </div>
        <div class="main-content">
          <h1>欢迎来到华迪家校通</h1>
          <p>
            欢迎来到华迪家校通（Hwadee-FSC），一个创新的家校互动平台，旨在构建一个更加紧密和高效的教育环境。我们致力于通过技术的力量，让家长、学生和教师之间的沟通变得更加便捷和实时。
          </p>
          <p>特色介绍：</p>
          <p>
            全面的学生管理：家长可以轻松跟踪孩子的学习进度和行为表现，教师能够快速更新学生信息，确保信息的准确性和时效性。
          </p>
          <p>
            作业与成绩管理：一个集成的系统，让家长随时了解孩子的作业提交情况和成绩变化，同时教师可以方便地记录和发布这些信息。
          </p>
          <p>
            智能考勤跟踪：通过自动化的考勤系统，家长和教师可以实时查看学生的出勤情况，加强了对学校日常活动的监督。
          </p>
          <p>
            家长参与：提供一个平台，让家长能够更积极地参与到孩子的教育过程中，共同促进孩子的成长和发展。
          </p>
          <p>
            教师协作：教师团队可以通过系统进行有效沟通和协作，共享教学资源和策略，提高教学质量。
          </p>
          <p>立即体验华迪家校通，开启家校共育的新篇章</p>
        </div>
      </el-main>
      <el-footer>华迪家校通</el-footer>
    </el-container>
  </el-container>
</template>

<script>
export default {
  name: "index",
  data() {
    return {
      images: [
        { src: "/p1.jpg" },
        { src: "/p2.jpg" },
        { src: "/p3.jpg" },
        { src: "/p4.jpg" },
      ],
      openeds: ["1"],
      isCollapse: false, //导航栏默认为展开
      close: false, //第二个图标默认隐藏
      open: true, //默认显示第一个图标
    };
  },
  methods: {
    isShow() {
      this.isCollapse = !this.isCollapse;
      this.open = !this.open;
      this.close = !this.close;
    },
  },
};
</script>

<style scoped>
.el-header,
.el-footer {
  background-color: #ffe4b5;
  color: #333;
  line-height: 60px;
  height: 100%;
  padding: 0 !important;
}

.el-aside {
  background-color: #ffeecd;
  color: #333;
  height: 100vh;
}

.el-main {
  background-color: #ffffff;
  color: #333;
}

/* 设置一级标题和二级标题的背景颜色 */
.el-submenu .el-submenu__title {
  background-color: #ffe4b5 !important;
}

.el-menu-item {
  background-color: #ffeeda;
}

.el-menu-item.is-active {
  background-color: #ffd700;
}

.el-menu-item:hover {
  background-color: #ffe4b5;
}

/*主体部分正文*/
.main-content {
  padding: 20px; /* 内容区域的内边距 */
  /* 其他样式，如字体大小、行高等 */
  font-size: 16px;
  line-height: 1.6;
}

.main-content h1 {
  color: #333; /* 标题颜色 */
}

body > .el-container {
  margin-bottom: 40px;
}

.logo {
  height: 60px;
  line-height: 60px;
  background-color: antiquewhite;
  text-align: center;
}

.logo h3 {
  margin: 0;
  height: 60px;
}

.el-menu {
  border-right-width: 0;
}

.el-menu-vertical:not(.el-menu--collapse) {
  width: 240px;
}

.trigger {
  height: 60px;
  display: flex;
  align-items: center;
  justify-content: center;
  cursor: pointer;
  width: 54px;
}

.trigger i {
  font-size: 20px;
}

.trigger:hover {
  background-color: #ffd700;
}

.carousel-image {
  width: 100%; /* 让图片宽度适应走马灯容器 */
  height: 100%; /* 让图片高度适应走马灯容器 */
  object-fit: cover; /* 确保图片覆盖整个容器，不会变形 */
}
</style>
<style>
.el-carousel__item h3 {
  color: #475669;
  font-size: 14px;
  opacity: 0.75;
  line-height: 150px;
  margin: 0;
}
</style>
