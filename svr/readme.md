古今隧道消防控制项目

### 1. **项目依赖**
项目使用了多种依赖库，涵盖了从数据库操作、文件处理、PLC通信到WebSocket等多个方面。通过数据库配置各个消防泵房的信息，灵活添加各个泵类型及响应的IP地址，实现对消防泵房的实时监控和控制。
使用s70协议与PLC设备进行通信，实现对PLC设备的实时监控和控制。
主要依赖包括：
- **Spring Boot**：用于构建Web应用和微服务。
- **MyBatis Plus**：用于简化数据库操作。
- **Hutool**：提供了丰富的工具类。
- **EasyExcel**：用于处理Excel文件。
- **Aspose**：用于处理Word、Excel、PPT等文件。
- **PLC通信**：通过`iot-communication`库实现与PLC设备的通信。
- **WebSocket**：用于实现实时通信。

### 2. **项目目录结构**
项目目录结构清晰，主要分为以下几个模块：
- **`src/main/java`**：包含所有Java源代码，按功能模块划分。
    - **`com.lkt.tunnelFire.web`**：包含Web相关的控制器、服务、实体类等。
    - **`com.lkt.tunnelFire.common`**：包含通用的工具类、配置类、异常处理等。
    - **`com.lkt.tunnelFire.plc`**：包含与PLC通信相关的代码，如PLC配置、实体类、服务等。
    - **`com.lkt.tunnelFire.dict`**：包含字典管理相关的代码，如字典实体、控制器、服务等。
    - **`com.lkt.tunnelFire.user`**：包含用户管理相关的代码，如用户实体、控制器、服务等。
- **`src/main/resources`**：包含配置文件、SQL脚本、静态资源等。
    - **`application.yml`**：Spring Boot的配置文件。
    - **`sql`**：包含数据库初始化脚本。
    - **`static`**：包含前端静态资源，如CSS、JS文件。
    - **`template`**：包含模板文件，如SQL模板。

### 3. **主要功能模块**
#### 3.1 **用户管理模块**
- **实体类**：`SysUser`、`SysRole`、`SysOrg`等，用于表示用户、角色、机构等数据。
- **控制器**：`SysUserController`、`SysRoleController`等，提供用户、角色的增删改查接口。
- **服务类**：`SysUserServiceImpl`、`SysRoleServiceImpl`等，实现业务逻辑。

#### 3.2 **字典管理模块**
- **实体类**：`SysDict`、`SysDictItem`、`SysDictTree`等，用于表示字典、字典项、字典树等数据。
- **控制器**：`DictController`，提供字典的增删改查接口。
- **服务类**：`SysDictServiceImpl`，实现字典相关的业务逻辑。

#### 3.3 **PLC通信模块**
- **实体类**：`StabilizBean`、`SewageBean`等，用于表示PLC设备的状态信息。
- **控制器**：`PlcDataController`，提供与PLC设备通信的接口。
- **服务类**：`PlcModelServiceImpl`，实现与PLC设备通信的业务逻辑。

#### 3.4 **文件处理模块**
- **工具类**：`Excel2PdfUtil`、`FileUtil`等，用于处理Excel、PDF等文件。
- **服务类**：`ExcelImportServiceImpl`，实现文件导入的业务逻辑。

#### 3.5 **WebSocket模块**
- **配置类**：`WebSocketConfig`，配置WebSocket。
- **服务类**：`WebSocketServer`，实现WebSocket通信。

### 4. **代码逻辑**
- **数据库操作**：通过MyBatis Plus进行数据库操作，简化了SQL编写。
- **异常处理**：通过`GlobalDefaultExceptionHandler`统一处理异常，返回友好的错误信息。
- **日志记录**：通过`LogAspect`实现AOP日志记录，记录方法的执行情况。
- **权限控制**：通过`Sa-Token`实现权限控制，确保只有授权用户才能访问特定资源。
- **文件处理**：通过`EasyExcel`和`Aspose`库处理Excel、Word等文件，支持文件导入导出。
- **PLC通信**：通过`iot-communication`库与PLC设备进行通信，获取设备状态信息。

### 5. **项目特点**
- **模块化设计**：项目按功能模块划分，代码结构清晰，便于维护和扩展。
- **依赖丰富**：项目使用了多种依赖库，涵盖了从数据库操作、文件处理到PLC通信等多个方面。
- **异常处理**：通过统一的异常处理机制，确保系统的健壮性。
- **日志记录**：通过AOP日志记录，方便排查问题。

### 6. **总结**
该项目是一个基于Spring Boot的Web应用，涵盖了用户管理、字典管理、PLC通信、文件处理等多个功能模块。项目结构清晰，依赖丰富，具有良好的扩展性和维护性。