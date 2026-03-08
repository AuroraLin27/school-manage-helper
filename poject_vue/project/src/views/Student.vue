<!-- <template>
    <div id="app">
        <p>{{ msg }}</p>
    </div>
</template>
<script>
    export default {
        name:"Car",
        data() {
            return {
                msg: '购物车页面'
        }
    }
}
</script>
<style>

</style> -->

<template>
    <el-card class="box-card">
      <!-- Dialog 对话框 弹出新增和修改表单 -->
      <el-row>
        <el-button size="mini" type="primary" @click="add">新增</el-button>
        <el-dialog :title="title" :visible.sync="dialogFormVisible" width="30%">
          <el-form :model="form" :rules="rules" ref="form">
            <el-form-item label="学生ID" prop="studentId" hidden>
              <el-input v-model="form.studentId" placeholder="请输入学生ID" style="width:80%"></el-input>
            </el-form-item>
            <el-form-item label="名字:" prop="studentName">
              <el-input v-model="form.studentName" placeholder="请输入学生名字" style="width:80%"></el-input>
            </el-form-item>
            <el-form-item label="性别:" prop="sex">
              <el-select v-model="form.sex" placeholder="请选择性别" style="width:80%">
                <el-option label="男" value="男"></el-option>
                <el-option label="女" value="女"></el-option>
              </el-select>
            </el-form-item>
            <el-form-item label="班级:" prop="studentClass">
              <el-input v-model.number="form.studentClass" placeholder="请输入学生班级" style="width:80%"></el-input>
            </el-form-item>
          </el-form>
          <div slot="footer" class="dialog-footer">
            <el-button @click="dialogFormVisible = false">取 消</el-button>
            <el-button type="primary" @click="submit()">提 交</el-button>
          </div>
        </el-dialog>
      </el-row>

      <!-- 表格 -->
      <el-table
        ref="singleTable"
        :data="tableData"
        style="width: 100%">
        <el-table-column
          type="selection"
          width="55">
        </el-table-column>
        <el-table-column
          property="studentId"
          label="学生ID"
          width="120"
          align="center">
        </el-table-column>
        <el-table-column
          property="studentName"
          label="名字"
          width="120"
          align="center">
        </el-table-column>
        <el-table-column
          property="sex"
          label="性别"
          width="120"
          align="center">
        </el-table-column>
        <el-table-column
          property="studentClass"
          label="班级"
          width="120"
          align="center">
        </el-table-column>
        <el-table-column label="操作" align="center">
          <template slot-scope="scope">
            <el-button
              size="mini"
              @click="edit(scope.$index, scope.row)">编辑
            </el-button>
            <el-button
              size="mini"
              type="danger"
              @click="remove(scope.$index, scope.row)">删除
            </el-button>
          </template>
        </el-table-column>
      </el-table>
    </el-card>
  </template>

  <script>
    export default {
      name: "Student",
      data() {
        return {
          title: '',
          currentRow: null,
          dialogFormVisible: false,
          form: {},
          tableData: [],
          rules: {
            studentName: [{required: true, message: '请输入学生名字', trigger: 'blur'}],
            sex: [{required: true, message: '请选择性别', trigger: 'change'}],
            studentClass: [{required: true, message: '请输入班级', trigger: 'blur'},
              {type: 'number', message: '班级必须为数字值', trigger: 'blur'},
              {pattern: /^(0|[1-9][0-9]{0,5}|1000000)$/, message: '范围在0-1000000', trigger: 'blur'}]
          }
        }
      },
      methods: {
        // 表单重置初始化
        reset() {
          this.form = {
            studentId: null,
            studentName: null,
            sex: null,
            studentClass: null
          }
        },

        // 增
        add() {
          this.reset()
          this.dialogFormVisible = true
          this.title = "新增学生数据"
        },

        // 删
        remove(index, row) {
          console.log(row.studentId)
          this.$axios({
            method: 'post',
            url: 'http://localhost:9090/student/student-remove/' + row.studentId,
          }).then((response) => {
            this.$message({
              message: '删除成功!',
              type: 'success'
            });
            this.getList();
          }).catch((error) => {
          })
        },

        // 改
        edit(index, row) {
          this.reset()
          this.form = JSON.parse(JSON.stringify(row));
          this.dialogFormVisible = true
          this.title = "修改学生数据"
        },

        //查
        getList() {
          this.$axios({
            method: 'get',
            url: 'http://localhost:9090/student/student-info',
          }).then((response) => {
            this.tableData = response.data
            console.log(this.tableData);
          }).catch((error) => {
          })
        },

        //提交按钮
        submit() {
          this.$refs['form'].validate((valid) => {
            if (valid) {
              if (this.form.studentId == null) {
                this.$axios({
                  method: 'post',
                  data: this.form,
                  url: 'http://localhost:9090/student/student-add',
                }).then((response) => {
                  this.$message({
                    message: '新增成功!',
                    type: 'success'
                  });
                  this.dialogFormVisible = false
                  this.getList();
                }).catch((error) => {
                })
              } else {
                this.$axios({
                  method: 'post',
                  data: this.form,
                  url: 'http://localhost:9090/student/student-edit',
                }).then((response) => {
                  this.$message({
                    message: '修改成功!',
                    type: 'success'
                  });
                  this.getList();
                  this.dialogFormVisible = false
                }).catch((error) => {
                })
              }
            } else {
              return false;
            }
          })
        }
      },
      mounted() {
        this.getList();
      }
    }
  </script>

  <style scoped>
  </style>