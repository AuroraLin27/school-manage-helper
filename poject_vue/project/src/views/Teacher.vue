<template>
  <el-card class="box-card">
    <!-- Dialog 对话框 弹出新增和修改表单 -->
    <el-row>
      <el-button size="mini" type="primary" @click="add">新增</el-button>
      <el-dialog :title="title" :visible.sync="dialogFormVisible" width="30%">
        <el-form :model="form" :rules="rules" ref="form">

<!--          <el-form-item label="Id:" hidden>-->
<!--            <el-input v-model="form.id"></el-input>-->
<!--          </el-form-item>-->

          <el-form-item label="老师ID" prop="teacherId" hidden>
            <el-input v-model="form.teacherId" placeholder="请输入老师ID" style="width:80%"></el-input>
          </el-form-item>

          <el-form-item label="名字:" prop="teacherName">
            <el-input v-model="form.teacherName" placeholder="请输入老师名字" style="width:80%"></el-input>
          </el-form-item>

          <el-form-item label="科目:" prop="subject">

            <el-select v-model="form.subject" placeholder="请选择科目" style="width:80%">
              <el-option label="语文" value="语文"></el-option>
              <el-option label="数学" value="数学"></el-option>
              <el-option label="英语" value="英语"></el-option>
              <el-option label="科学" value="科学"></el-option>
            </el-select>

          </el-form-item>

          <el-form-item label="职称:" prop="position">
            <el-input v-model="form.position" placeholder="请输入老师职称" style="width:80%"></el-input>
          </el-form-item>

          <el-form-item label="电话:" prop="phoneNumber">
            <el-input v-model.number="form.phoneNumber" placeholder="请输入老师电话" style="width:80%"></el-input>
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
          property="teacherId"
          label="老师ID"
          width="120"
          align="center">
      </el-table-column>
      <el-table-column
          property="teacherName"
          label="名字"
          width="120"
          align="center">
      </el-table-column>
      <el-table-column
          property="subject"
          label="科目"
          width="120"
          align="center">
      </el-table-column>
      <el-table-column
          property="position"
          label="职称"
          width="120"
          align="center">
      </el-table-column>
      <el-table-column
          property="phoneNumber"
          label="电话"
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
  name: "Teacher",
  data() {
    return {
      title: '',
      currentRow: null,
      dialogFormVisible: false,
      form: {},
      tableData: [],
      rules: {
        //teacherId: [{required: true, message: '请输入老师ID', trigger: 'blur'},
          // {type: 'number', message: '老师ID必须为数字值', trigger: 'blur'},
          //{pattern: /^(0|[1-9][0-9]{0,5}|1000000)$/, message: '范围在0-1000000', trigger: 'blur'}],
        teacherName: [{required: true, message: '请输入老师名字', trigger: 'blur'}],
        subject: [{required: true, message: '请选择科目', trigger: 'change'}],
        position: [{required: true, message: '请输入职称', trigger: 'blur'}],
        phoneNumber: [{ required: true,message: '请输入手机号码',trigger: 'blur'}]
      }
    }
  },
  methods: {
    // 表单重置初始化
    reset() {
      this.form = {
        teacherId: null,
        teacherName: null,
        subject: null,
        position: null,
        phoneNumber: null
      }
    },

    // 增
    add() {
      this.reset()
      this.dialogFormVisible = true
      this.title = "新增老师数据"
    },

    // 删
    remove(index, row) {
      console.log(row.teacherId)
      this.$axios({
        method: 'post',
        url: 'http://localhost:9090/teacher/remove/' + row.teacherId,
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
      this.title = "修改老师数据"
    },

    //查
    getList() {
      this.$axios({
        method: 'get',
        url: 'http://localhost:9090/teacher/teacherInfo',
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
          if (this.form.teacherId == null) {
            this.$axios({
              method: 'post',
              data: this.form,
              url: 'http://localhost:9090/teacher/add',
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
              url: 'http://localhost:9090/teacher/edit',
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