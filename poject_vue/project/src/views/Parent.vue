<template>
  <el-card class="box-card">
    <!-- Dialog 对话框 弹出新增和修改表单 -->
    <el-row>
      <el-button size="mini" type="primary" @click="add">新增</el-button>
      <el-dialog :title="title" :visible.sync="dialogFormVisible" width="30%">
        <el-form :model="form" :rules="rules" ref="form">
          <el-form-item label="家长ID" prop="parentId" hidden>
            <el-input v-model="form.parentId" placeholder="请输入家长ID" style="width:80%"></el-input>
          </el-form-item>
          <el-form-item label="学生ID" prop="studentId">
            <el-input v-model.number="form.studentId" placeholder="请输入学生ID" style="width:80%"></el-input>
          </el-form-item>
          <el-form-item label="家长名字:" prop="parentName">
            <el-input v-model="form.parentName" placeholder="请输入家长名字" style="width:80%"></el-input>
          </el-form-item>
          <el-form-item label="电话:" prop="phone">
            <el-input v-model="form.phone" placeholder="请输入家长电话" style="width:80%"></el-input>
          </el-form-item>
          <el-form-item label="地址:" prop="address">
            <el-input v-model="form.address" placeholder="请输入地址" style="width:80%"></el-input>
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
          property="parentId"
          label="家长ID"
          width="120"
          align="center">
      </el-table-column>
      <el-table-column
          property="studentId"
          label="学生ID"
          width="120"
          align="center">
      </el-table-column>
      <el-table-column
          property="parentName"
          label="家长名字"
          width="120"
          align="center">
      </el-table-column>
      <el-table-column
          property="phone"
          label="电话"
          width="120"
          align="center">
      </el-table-column>
      <el-table-column
          property="address"
          label="地址"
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
  name: "Parent",
  data() {
    return {
      title: '',
      currentRow: null,
      dialogFormVisible: false,
      form: {},
      tableData: [],
      rules: {
        studentId: [{required: true, message: '请输入学生ID', trigger: 'blur'},
           {type: 'number', message: '学生ID必须为数字值', trigger: 'blur'},
           {pattern: /^(0|[1-9][0-9]{0,5}|1000000)$/, message: '范围在0-1000000', trigger: 'blur'}],
        parentName: [{required: true, message: '请输入家长名字', trigger: 'blur'}],
        phone: [{required: true, message: '请输入家长电话', trigger: 'change'}],
        address: [{required: true, message: '请输入地址', trigger: 'change'}],
      }
    }
  },
  methods: {
    // 表单重置初始化
    reset() {
      this.form = {
        parentId: null,
        studentId: null,
        parentName: null,
        phone: null,
        address: null
      }
    },

    // 增
    add() {
      this.reset()
      this.dialogFormVisible = true
      this.title = "新增家长数据"
    },

    // 删
    remove(index, row) {
      console.log(row.parentId)
      this.$axios({
        method: 'post',
        url: 'http://localhost:9090/parent/delete/' + row.parentId,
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
      this.title = "修改家长数据"
    },

    //查
    getList() {
      this.$axios({
        method: 'get',
        url: 'http://localhost:9090/parent/list',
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
          if (this.form.parentId == null) {
            this.$axios({
              method: 'post',
              data: this.form,
              url: 'http://localhost:9090/parent/insert',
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
              url: 'http://localhost:9090/parent/update',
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
