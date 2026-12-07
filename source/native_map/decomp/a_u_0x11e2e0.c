__int64 *__fastcall sub_46EF35C0E2E0(
        __int64 a1,
        __int64 *a2,
        __int64 *a3,
        __int64 a4,
        void *a5,
        void *a6,
        void *a7,
        void *a8,
        __int64 (__fastcall *a9)(),
        void *a10,
        void *a11,
        __int64 (__fastcall *a12)(),
        void *a13,
        void *a14,
        __int64 (__fastcall *a15)(),
        void *a16,
        void *a17,
        __int64 (__fastcall *a18)(),
        void *a19,
        void *a20,
        __int64 (__fastcall *a21)(),
        void *a22,
        void *a23,
        __int64 (__fastcall *a24)(),
        void *a25,
        void *a26,
        void *a27,
        void *a28,
        void *a29,
        __int64 (__fastcall *a30)(),
        void *a31,
        void *a32,
        __int64 (__fastcall *a33)(),
        void *a34,
        void *a35,
        __int64 (__fastcall *a36)(),
        void *a37,
        void *a38,
        __int64 (__fastcall *a39)(),
        void *a40,
        void *a41,
        __int64 (__fastcall *a42)(),
        void *a43,
        void *a44,
        __int64 (__fastcall *a45)(),
        void *a46,
        void *a47,
        __int64 (__fastcall *a48)(),
        void *a49,
        void *a50,
        __int64 (__fastcall *a51)(),
        void *a52,
        void *a53,
        __int64 (__fastcall *a54)(),
        void *a55,
        void *a56,
        __int64 (__fastcall *a57)(),
        void *a58,
        void *a59,
        __int64 (__fastcall *a60)(),
        void *a61,
        void *a62,
        __int64 (__fastcall *a63)(),
        void *a64)
{
  __int64 *result; // rax
  __int64 v65; // rdx
  __int64 v66; // rsi
  void *v67; // [rsp+2B8h] [rbp+20h] BYREF

  result = a2;
  v65 = *a3;
  if ( *a3 != 0 )
  {
    v66 = *result;
    if ( *result != 0 )
    {
      v67 = &unk_46EF43E2E568;
      a5 = &unk_46EF43E2E564;
      a6 = &unk_46EF40A72C90;
      a7 = &unk_46EF43E2E612;
      a8 = &unk_46EF43E2F322;
      a9 = sub_46EF40A72CA0;
      a10 = &unk_46EF43E2E64C;
      a11 = &unk_46EF43E2F32D;
      a12 = sub_46EF40A743B0;
      a13 = &unk_46EF43E2EDE8;
      a14 = &unk_46EF43E2F337;
      a15 = sub_46EF40A780F0;
      a16 = &unk_46EF43E2F3A1;
      a17 = &unk_46EF43E2F337;
      a18 = sub_46EF40A781F0;
      a19 = &unk_46EF43E2E997;
      a20 = &unk_46EF43E338EC;
      a21 = sub_46EF40A782F0;
      a22 = &unk_46EF43E2F3F2;
      a23 = &unk_46EF43E338EC;
      a24 = sub_46EF40A783F0;
      a25 = &unk_46EF43E2E242;
      a26 = &unk_46EF43E2E229;
      a27 = &unk_46EF40A784F0;
      a28 = &unk_46EF43E2E242;
      a29 = &unk_46EF43E2EC80;
      a30 = sub_46EF40A78500;
      a31 = &unk_46EF43E2E242;
      a32 = &unk_46EF43E2ECA0;
      a33 = sub_46EF40A78DF0;
      a34 = &unk_46EF43E2E242;
      a35 = &unk_46EF43E2ECC0;
      a36 = sub_46EF40A7AB20;
      a37 = &unk_46EF43E2E242;
      a38 = &unk_46EF43E2ECF0;
      a39 = sub_46EF40A7AC20;
      a40 = &unk_46EF43E2E242;
      a41 = &unk_46EF43E2E4C0;
      a42 = sub_46EF40A7B790;
      a43 = &unk_46EF43E2F344;
      a44 = &unk_46EF43E2E238;
      a45 = sub_46EF40A7C940;
      a46 = &unk_46EF43E2E242;
      a47 = &unk_46EF43E2E23E;
      a48 = sub_46EF40A7D800;
      a49 = &unk_46EF43E2F340;
      a50 = &unk_46EF43E2E250;
      a51 = sub_46EF40A7E280;
      a52 = &unk_46EF43E2E587;
      a53 = &unk_46EF43E2E270;
      a54 = sub_46EF40A7EA60;
      a55 = &unk_46EF43E2E612;
      a56 = &unk_46EF43E2E270;
      a57 = sub_46EF40A7EEE0;
      a58 = &unk_46EF43E2E56E;
      a59 = &unk_46EF43E2E2D0;
      a60 = sub_46EF40A7F2C0;
      a61 = &unk_46EF43E2E587;
      a62 = &unk_46EF43E2E2F0;
      a63 = sub_46EF40A812A0;
      a64 = &unk_46EF43E2E612;
      STACK[0x4A0] = (unsigned __int64)&unk_46EF43E2E2F0;
      STACK[0x4A8] = (unsigned __int64)sub_46EF40A81A20;
      STACK[0x4B0] = (unsigned __int64)&unk_46EF43E2F38B;
      STACK[0x4B8] = (unsigned __int64)&unk_46EF43E2E360;
      STACK[0x4C0] = (unsigned __int64)sub_46EF40A81E80;
      STACK[0x4C8] = (unsigned __int64)&unk_46EF43E2E2C0;
      STACK[0x4D0] = (unsigned __int64)&unk_46EF43E2E380;
      STACK[0x4D8] = (unsigned __int64)sub_46EF40A853A0;
      STACK[0x4E0] = (unsigned __int64)&unk_46EF43E2E2C0;
      STACK[0x4E8] = (unsigned __int64)&unk_46EF43E2E420;
      STACK[0x4F0] = (unsigned __int64)sub_46EF40A871B0;
      STACK[0x4F8] = (unsigned __int64)&unk_46EF43E2E587;
      STACK[0x500] = (unsigned __int64)&unk_46EF43E2E4C0;
      STACK[0x508] = (unsigned __int64)sub_46EF40A87830;
      STACK[0x510] = (unsigned __int64)&unk_46EF43E34FD0;
      STACK[0x518] = (unsigned __int64)&unk_46EF43E2E23E;
      STACK[0x520] = (unsigned __int64)sub_46EF40A889F0;
      result = (__int64 *)(*(__int64 (__fastcall **)(__int64, __int64, void **, __int64))(*(_QWORD *)v66 + 1720LL))(
                            v66,
                            v65,
                            &v67,
                            26);
      if ( (int)result < 0 )
      {
        result = (__int64 *)(*(__int64 (__fastcall **)(__int64))(*(_QWORD *)v66 + 1824LL))(v66);
        if ( (_BYTE)result != 0 )
          return (__int64 *)(*(__int64 (__fastcall **)(__int64))(*(_QWORD *)v66 + 128LL))(v66);
      }
    }
  }
  return result;
}
