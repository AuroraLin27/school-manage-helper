<template>
  <el-card class="box-card">
    <!-- Dialog 对话框 弹出新增和修改表单 -->
    <el-row>
      <el-button size="mini" type="primary" @click="add">新增</el-button>
      <el-dialog :title="title" :visible.sync="dialogFormVisible" width="30%">
        <el-form :model="form" :rules="rules" ref="form">

          <el-form-item label="成绩Id:" prop="gradeId" hidden>
            <el-input v-model="form.gradeId" placeholder="请输入成绩ID" style="width:80%"></el-input>
          </el-form-item>

          <el-form-item label="学生Id:" prop="studentId">
            <el-input v-model.number="form.studentId" placeholder="请输入学生ID" style="width:80%"></el-input>
          </el-form-item>

          <el-form-item label="姓名:" prop="studentName" hidden>
            <el-input v-model="form.studentName" placeholder="请输入姓名" style="width:80%"></el-input>
          </el-form-item>

          <el-form-item label="科目:" prop="subject">
            <el-input v-model="form.subject" placeholder="请输入科目" style="width:80%"></el-input>
          </el-form-item>

          <el-form-item label="考试时间:" prop="examTime">
            <el-date-picker
                v-model="form.examTime"
                type="datetime"
                placeholder="选择日期时间"
                format="yyyy-MM-dd"
            value-format="yyyy-MM-dd"
            style="width: 80%">
            </el-date-picker>
          </el-form-item>

          <el-form-item label="分数:" prop="score">
            <el-input v-model.number="form.score" placeholder="请输入分数" style="width:80%"></el-input>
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
          property="gradeId"
          label="成绩ID"
          width="50"
          align="center">
      </el-table-column>
      <el-table-column
          property="studentId"
          label="学生ID"
          width="50"
          align="center">
      </el-table-column>
      <el-table-column
          property="studentName"
          label="姓名"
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
          property="examTime"
          label="考试时间"
          width="120"
          align="center">
      </el-table-column>
      <el-table-column
          property="score"
          label="分数"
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
  name: "Grade",
  data() {
    return {
      examTimeInput: '', // 用户输入的时间字符串
      examTime: null, // 转换后的Date对象
      title: '',
      currentRow: null,
      dialogFormVisible: false,
      form: {},
      tableData: [],
      rules: {
        studentId: [{required: true, message: '请输入学生ID', trigger: 'blur'},
          {type: 'number', message: '学生ID必须为数字值', trigger: 'blur'},
          {pattern: /^(0|[1-9][0-9]{0,5}|1000000)$/, message: '范围在0-1000000', trigger: 'blur'}],
        subject: [{required: true, message: '请输入科目', trigger: 'blur'}],
        examTime:[{requiscore: [{required: true, message: '请输入分数', trigger: 'blur'},
            {type: 'number', message: '分数必须为数字值', trigger: 'blur'},
            {pattern: /^(0|[1-9]\d?|100)$/, message: '范围在0-100', trigger: 'blur'}],
          red: true, message: '请输入日期', trigger: 'blur'}]
      }
    }
  },
  methods: {

    // 表单重置初始化
    reset() {
      this.form = {
        gradeId: null,
        studentId: null,
        studentName: null,
        subject: null,
        examTime: null,
        score: null
      }
    },

    // 增
    add() {
      this.reset()
      this.dialogFormVisible = true
      this.title = "新增学生成绩数据"
    },

    // 删
    remove(index, row) {
      console.log(row.gradeId)
      this.$axios({
        method: 'post',
        url: 'http://localhost:9090/grade/grade-remove/' + row.gradeId,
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
      this.title = "修改学生成绩数据"
    },

    //查
    getList() {
      this.$axios({
        method: 'get',
        url: 'http://localhost:9090/grade/grade-info',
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
          if (this.form.gradeId == null) {
            this.$axios({
              method: 'post',
              data: this.form,
              url: 'http://localhost:9090/grade/grade-add',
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
              url: 'http://localhost:9090/grade/grade-edit',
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
    },
  },
  mounted() {
    this.getList();
  }
}
</script>


<style scoped>
</style>