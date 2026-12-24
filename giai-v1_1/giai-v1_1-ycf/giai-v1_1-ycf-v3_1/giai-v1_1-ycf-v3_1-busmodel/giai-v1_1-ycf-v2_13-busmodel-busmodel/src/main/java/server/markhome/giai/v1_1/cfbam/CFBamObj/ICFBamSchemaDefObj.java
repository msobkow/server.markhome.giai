/*
 *	server.markhome.giai.v1_1.ycf.v3_1.busmodel.busmodel - Guided Intelligence Architecture Implementation v1.1 Yorkton Code Fractal 3.1 Generated Business Application Model
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow (mark.sobkow@gmail.com)
 *
 *	These driver data files are part of MSS Code Factory 3.1, intended to be used with the Yorkton Code Fractal 3.1 Knowledge Base and executables.
 *
 *	LICENSE INFORMATION
 *
 *	The GiAI 1.1 Yorkton Code Fractal 3.1 Generated Business Application Model source code components are Licensed under the GiAI Ethical General Public License, Version 1.1 or later,
 *	or under a GiAI Ethical Commercial License purchased from Mark Stephen Sobkow by contacting him at mark.sobkow@gmail.com and negotiating terms to cover your legal requirements
 *	for your product and tool development plans, arranging payment using Canadian legal currency transfer facilities, and receiving your customized Commercial License
 *	granting permission to extend and enhance the licensed code.  The specific terms of the Commercial License grants are negotiated on a per-client basis.
 *
 *	GiAI 1.1 Yorkton Code Fractal 3.1 Generated Business Application Model is an "ethical" project because all of the source code requires that users, developers, integrators, or
 *	distributors of any kind that rely on this code base are required to comply with International Human Rights Treaties as signed on to by Canada and interpreted by our Supreme Court
 *	of Canada, usually through Canadian Charter of Rights cases.  The Canadian Charter of Rights isn't a perfect document, but in combination with our Treaty Agreements and Supreme Court
 *	interpretations, it provides solid guarantees of mutual respect, a healthy environment, the opportunities for personal growth and gain, the right to own property, the right to make
 *	political and religious choices as you see fit, and to expect to be treated with a modicum of courtesy in public.  These rights don't just apply to Canadian Citizens, but to anybody
 *	who is in Canada that is a Human Being regardless of race, creed, sex, or sexual orientation.  The sole exception I impose to the usual Supreme Court of Canada rulings is that the
 *	GiAI Ethical licenses DO NOT recognize the use of the "Notwithstanding Clause" of the Canadian Constitution to override the HUMAN RIGHTS guaranteed by the Canadian Charter of Rights.
 *	Human Rights are endemic to being a human being and may NOT be overridden nor taken away at the stroke of a pen by any level of government in Canada or elsewhere.
 *
 *	No exceptions.
 *
 *	Our Human Rights are a key aspect of what it means to be Canadian.
 *
 *	Because the key technologies of GiAI are licensed under Ethical GPL and Ethical LGPL terms, only civilized nations that respect human rights as described by the Canadian
 *	Charter of Rights and interpreted by the Canadian Supreme Court are allowed access to the GiAI technology. If your nation is guilty of war crimes, genocide, invading other
 *	nations, assaulting other nations physically, psychologically, or financially, or any other similar violation of the fundamental human right to life and the pursuit of a
 *	happy, secure, safe environment to enjoy it in, you are denied access until such time as you can demonstrate consistently civilized behaviour and that the systemic Human
 *	Rights Issues with your Nation, State, Territory, Province, District, or Region have been addressed and will not recur. Until such time as the issues have been addressed,
 *	no business, organization, group, department, government, agency, or other legal entity within the boundaries of the affected legal domain has the authority to leverage
 *	or even possess GiAI technology.
 *
 *
 *	COMMERCIAL LICENSE OPTIONS
 *
 *	In the event that you purchase an Ethical Commercial Development License, your License will be terminated if your organization distributes the application source
 *	code externally, allows external users to access the resulting applications, or the organization is rebranded, merged, or restructured, or if you violate International
 *	or Canadian Legal Restrictions on Software Development and Deployment, or if your nation, state, province, or territory violates human rights as described above. An
 *	Ethical Development License grants the right to leverage the GiAI technology on internal projects, usually with internal modifications and changes made to suit the
 *	business environment of the client, but not to deploy or expose the software so implemented for use by external agents of any capacity to the organization. Only
 *	direct employees of the organization may even use the resulting software.
 *
 *	In the event that you purchase an Ethical Commercial Deployment License, you are granted the rights of an Ethical Commercial Development License, and additionally granted
 *	the right to distribute unmodified GiAI code that your application needs so that the general public can access and use your application and code base, including any
 *	organizational or business partners that you may have.
 *
 *	In the event that you purchase an Ethical Commercial Distribution License, you are granted the rights of an Ethical Commercial Deployment License, and additionally
 *	granted the right to distribute GiAI code that has been customized and modified for your application needs so that the general public can access and use your application
 *	and code base.
 *
 *	In the event that you purchase an Ethical Transferrable Commercial License, you are granted the rights of an Ethical Commercial Distribution License, and additionally
 *	granted the rights to transfer your to transfer your Ethical Commercial Distribution License and Code Based to another entity of the same or smaller scope and scale of
 *	service provisioning, divesting yourself of the asset (presumably at a profit to the organization.) If the transferee serves a larger community or is a larger organization,
 *	the terms of the license have to be renegotiated and adjusted accordingly.
 *
 *	Any one of these Licenses comprises your organization's "License". You may not use these files nor derive variations of them except in compliance with the License or
 *	Commercial License applicable to the source code files in question.
 *
 *	The GiAI Ethical Library General Public License, Version 1.1, the GiAI Ethical General Public License, Version 1.1, and the Samples of the GiAI Commercial License permission
 *	grants, Version 1.1 are available at the following URL.  You should also have received samples of the various GiAI licenses with this module of application code or
 *	driver data as applicable to the module and/or sub-elements of the module.
 *
 *		https://msobkow.github.io/mark-stephen-sobkows-licenses/
 *
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/GiAI-1.1-Ethical-General-Public-License.txt
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/GiAI-1.1-Ethical-Library-General-Public-License.txt
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/Sample-GiAI-1.1-Ethical-Commercial-Development-License.txt
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/Sample-GiAI-1.1-Ethical-Commercial-Deployment-License.txt
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/Sample-GiAI-1.1-Ethical-Commercial-Distribution-License.txt
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/Sample-GiAI-1.1-Transferrable-Ethical-Commercial-License.txt
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/GNU-GPL-3.0-With-Classpath-Exception-License.txt
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/GNU-LGPL-3.0-With-Classpath-Exception-License.txt
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/APACHE-2.0-License.txt
 *
 *	You may obtain copies of the General Public License and Library General Public License at the following URL if copies have not been included with this source code module:
 *
 *	    http://gnu.org/
 *
 *	You may obtain copies of the Apache License URL if copies have not been included with this source code module:
 *
 *	    http://apache.org/
 *
 *	Unless required by applicable law or agreed to in writing, software distributed under the Licenses is distributed on an "AS IS" BASIS, WITHOUT WARRANTIES OF ANY KIND,
 *	either express or implied, unless required by International Law and Treaty Agreements with Canada as a Signatory as interpreted by the International Criminal Court, the Canadian
 *	Constition, the Canadian Charter of Rights, or Canadian Federal Law as interpreted by our Supreme Court of Canada.  See the Licenses for the specific language governing permissions
 *	and limitations under the Licenses.
 *
 *	If you wish to modify and use this code without publishing your changes, or integrate it with proprietary code, please contact Mark Stephen Sobkow for a commercial license
 *	at mail:mark.sobkow@gmail.com.
 *
 *	SPDX-License-Identifier: LicenseRef-GiAI-1.1-Ethical-General-Public-License
 */

package server.markhome.giai.v1_1.ycf.v3_1.busmodel.busmodel;

import java.math.*;
import java.sql.*;
import java.text.*;
import java.util.*;
import server.markhome.giai.v1_1.ycf.v2_13.cfbam.cfbam.*;
import server.markhome.giai.v1_1.ycf.v2_13.cflib.cflib.*;
import server.markhome.giai.v1_1.ycf.v2_13.cflib.cflib.xml.*;
import server.markhome.giai.v1_1.ycf.v2_13.cfsec.cfsec.*;
import server.markhome.giai.v1_1.ycf.v2_13.cfint.cfint.*;
import server.markhome.giai.v1_1.ycf.v2_13.cfsec.cfsecobj.*;
import server.markhome.giai.v1_1.ycf.v2_13.cfint.cfintobj.*;
import server.markhome.giai.v1_1.ycf.v2_13.cfbam.cfbam.*;

public interface ICFBamSchemaDefObj
	extends ICFBamScopeObj
{
	/**
	 *	Get the current edition of this SchemaDef instance as a ICFBamSchemaDefEditObj.
	 *
	 *	@return	The ICFBamSchemaDefEditObj edition of this instance.
	 */
	ICFBamSchemaDefEditObj getEditAsSchemaDef();

	/**
	 *	Get the ICFBamSchemaDefTableObj table cache which manages this instance.
	 *
	 *	@return	ICFBamSchemaDefTableObj table cache which manages this instance.
	 */
	ICFBamSchemaDefTableObj getSchemaDefTable();

	/**
	 *	Get the CFBamSchemaDefBuff instance which currently backs this instance.
	 *	<p>
	 *	This value <i>will</i> change for read-only instances, so you should
	 *	not hold on to the value as a reference anywhere outside the current call stack.
	 *
	 *	@return	CFBamSchemaDefBuff instance which currently backs this object.
	 */
	CFBamSchemaDefBuff getSchemaDefBuff();

	/**
	 *	Get the required long attribute MinorVersionId.
	 *
	 *	@return	The required long attribute MinorVersionId.
	 */
	long getRequiredMinorVersionId();

	/**
	 *	Get the required String attribute Name.
	 *
	 *	@return	The required String attribute Name.
	 */
	String getRequiredName();

	/**
	 *	Get the optional String attribute DbName.
	 *
	 *	@return	The optional String attribute DbName.
	 */
	String getOptionalDbName();

	/**
	 *	Get the optional String attribute ShortName.
	 *
	 *	@return	The optional String attribute ShortName.
	 */
	String getOptionalShortName();

	/**
	 *	Get the optional String attribute Label.
	 *
	 *	@return	The optional String attribute Label.
	 */
	String getOptionalLabel();

	/**
	 *	Get the optional String attribute ShortDescription.
	 *
	 *	@return	The optional String attribute ShortDescription.
	 */
	String getOptionalShortDescription();

	/**
	 *	Get the optional String attribute Description.
	 *
	 *	@return	The optional String attribute Description.
	 */
	String getOptionalDescription();

	/**
	 *	Get the required String attribute CopyrightPeriod.
	 *
	 *	@return	The required String attribute CopyrightPeriod.
	 */
	String getRequiredCopyrightPeriod();

	/**
	 *	Get the required String attribute CopyrightHolder.
	 *
	 *	@return	The required String attribute CopyrightHolder.
	 */
	String getRequiredCopyrightHolder();

	/**
	 *	Get the required String attribute AuthorEMail.
	 *
	 *	@return	The required String attribute AuthorEMail.
	 */
	String getRequiredAuthorEMail();

	/**
	 *	Get the required String attribute ProjectURL.
	 *
	 *	@return	The required String attribute ProjectURL.
	 */
	String getRequiredProjectURL();

	/**
	 *	Get the required String attribute PublishURI.
	 *
	 *	@return	The required String attribute PublishURI.
	 */
	String getRequiredPublishURI();

	/**
	 *	Get the required String attribute CommonLicenseCode.
	 *
	 *	@return	The required String attribute CommonLicenseCode.
	 */
	String getRequiredCommonLicenseCode();

	/**
	 *	Get the required String attribute CommonLicenseName.
	 *
	 *	@return	The required String attribute CommonLicenseName.
	 */
	String getRequiredCommonLicenseName();

	/**
	 *	Get the required String attribute CommonLicenseText.
	 *
	 *	@return	The required String attribute CommonLicenseText.
	 */
	String getRequiredCommonLicenseText();

	/**
	 *	Get the optional String attribute ClientXFaceLicenseCode.
	 *
	 *	@return	The optional String attribute ClientXFaceLicenseCode.
	 */
	String getOptionalClientXFaceLicenseCode();

	/**
	 *	Get the optional String attribute ClientXFaceLicenseName.
	 *
	 *	@return	The optional String attribute ClientXFaceLicenseName.
	 */
	String getOptionalClientXFaceLicenseName();

	/**
	 *	Get the optional String attribute ClientXFaceLicenseText.
	 *
	 *	@return	The optional String attribute ClientXFaceLicenseText.
	 */
	String getOptionalClientXFaceLicenseText();

	/**
	 *	Get the optional String attribute ClientImplLicenseCode.
	 *
	 *	@return	The optional String attribute ClientImplLicenseCode.
	 */
	String getOptionalClientImplLicenseCode();

	/**
	 *	Get the optional String attribute ClientImplLicenseName.
	 *
	 *	@return	The optional String attribute ClientImplLicenseName.
	 */
	String getOptionalClientImplLicenseName();

	/**
	 *	Get the optional String attribute ClientImplLicenseText.
	 *
	 *	@return	The optional String attribute ClientImplLicenseText.
	 */
	String getOptionalClientImplLicenseText();

	/**
	 *	Get the optional String attribute ServerXFaceLicenseCode.
	 *
	 *	@return	The optional String attribute ServerXFaceLicenseCode.
	 */
	String getOptionalServerXFaceLicenseCode();

	/**
	 *	Get the optional String attribute ServerXFaceLicenseName.
	 *
	 *	@return	The optional String attribute ServerXFaceLicenseName.
	 */
	String getOptionalServerXFaceLicenseName();

	/**
	 *	Get the optional String attribute ServerXFaceLicenseText.
	 *
	 *	@return	The optional String attribute ServerXFaceLicenseText.
	 */
	String getOptionalServerXFaceLicenseText();

	/**
	 *	Get the optional String attribute ServerImplLicenseCode.
	 *
	 *	@return	The optional String attribute ServerImplLicenseCode.
	 */
	String getOptionalServerImplLicenseCode();

	/**
	 *	Get the optional String attribute ServerImplLicenseName.
	 *
	 *	@return	The optional String attribute ServerImplLicenseName.
	 */
	String getOptionalServerImplLicenseName();

	/**
	 *	Get the optional String attribute ServerImplLicenseText.
	 *
	 *	@return	The optional String attribute ServerImplLicenseText.
	 */
	String getOptionalServerImplLicenseText();

	/**
	 *	Get the optional String attribute JSchemaObjImport.
	 *
	 *	@return	The optional String attribute JSchemaObjImport.
	 */
	String getOptionalJSchemaObjImport();

	/**
	 *	Get the optional String attribute JSchemaObjInterface.
	 *
	 *	@return	The optional String attribute JSchemaObjInterface.
	 */
	String getOptionalJSchemaObjInterface();

	/**
	 *	Get the optional String attribute JSchemaObjMembers.
	 *
	 *	@return	The optional String attribute JSchemaObjMembers.
	 */
	String getOptionalJSchemaObjMembers();

	/**
	 *	Get the optional String attribute JSchemaObjImplementation.
	 *
	 *	@return	The optional String attribute JSchemaObjImplementation.
	 */
	String getOptionalJSchemaObjImplementation();

	/**
	 *	Get the optional String attribute JDb2LUWSchemaObjMembers.
	 *
	 *	@return	The optional String attribute JDb2LUWSchemaObjMembers.
	 */
	String getOptionalJDb2LUWSchemaObjMembers();

	/**
	 *	Get the optional String attribute JDb2LUWSchemaObjImpl.
	 *
	 *	@return	The optional String attribute JDb2LUWSchemaObjImpl.
	 */
	String getOptionalJDb2LUWSchemaObjImpl();

	/**
	 *	Get the optional String attribute JDb2LUWSchemaObjImport.
	 *
	 *	@return	The optional String attribute JDb2LUWSchemaObjImport.
	 */
	String getOptionalJDb2LUWSchemaObjImport();

	/**
	 *	Get the optional String attribute JMSSqlSchemaObjMembers.
	 *
	 *	@return	The optional String attribute JMSSqlSchemaObjMembers.
	 */
	String getOptionalJMSSqlSchemaObjMembers();

	/**
	 *	Get the optional String attribute JMSSqlSchemaObjImpl.
	 *
	 *	@return	The optional String attribute JMSSqlSchemaObjImpl.
	 */
	String getOptionalJMSSqlSchemaObjImpl();

	/**
	 *	Get the optional String attribute JMSSqlSchemaObjImport.
	 *
	 *	@return	The optional String attribute JMSSqlSchemaObjImport.
	 */
	String getOptionalJMSSqlSchemaObjImport();

	/**
	 *	Get the optional String attribute JMySqlSchemaObjMembers.
	 *
	 *	@return	The optional String attribute JMySqlSchemaObjMembers.
	 */
	String getOptionalJMySqlSchemaObjMembers();

	/**
	 *	Get the optional String attribute JMySqlSchemaObjImpl.
	 *
	 *	@return	The optional String attribute JMySqlSchemaObjImpl.
	 */
	String getOptionalJMySqlSchemaObjImpl();

	/**
	 *	Get the optional String attribute JMySqlSchemaObjImport.
	 *
	 *	@return	The optional String attribute JMySqlSchemaObjImport.
	 */
	String getOptionalJMySqlSchemaObjImport();

	/**
	 *	Get the optional String attribute JOracleSchemaObjMembers.
	 *
	 *	@return	The optional String attribute JOracleSchemaObjMembers.
	 */
	String getOptionalJOracleSchemaObjMembers();

	/**
	 *	Get the optional String attribute JOracleSchemaObjImpl.
	 *
	 *	@return	The optional String attribute JOracleSchemaObjImpl.
	 */
	String getOptionalJOracleSchemaObjImpl();

	/**
	 *	Get the optional String attribute JOracleSchemaObjImport.
	 *
	 *	@return	The optional String attribute JOracleSchemaObjImport.
	 */
	String getOptionalJOracleSchemaObjImport();

	/**
	 *	Get the optional String attribute JPgSqlSchemaObjMembers.
	 *
	 *	@return	The optional String attribute JPgSqlSchemaObjMembers.
	 */
	String getOptionalJPgSqlSchemaObjMembers();

	/**
	 *	Get the optional String attribute JPgSqlSchemaObjImpl.
	 *
	 *	@return	The optional String attribute JPgSqlSchemaObjImpl.
	 */
	String getOptionalJPgSqlSchemaObjImpl();

	/**
	 *	Get the optional String attribute JPgSqlSchemaObjImport.
	 *
	 *	@return	The optional String attribute JPgSqlSchemaObjImport.
	 */
	String getOptionalJPgSqlSchemaObjImport();

	/**
	 *	Get the optional String attribute JRamSchemaObjMembers.
	 *
	 *	@return	The optional String attribute JRamSchemaObjMembers.
	 */
	String getOptionalJRamSchemaObjMembers();

	/**
	 *	Get the optional String attribute JRamSchemaObjImpl.
	 *
	 *	@return	The optional String attribute JRamSchemaObjImpl.
	 */
	String getOptionalJRamSchemaObjImpl();

	/**
	 *	Get the optional String attribute JRamSchemaObjImport.
	 *
	 *	@return	The optional String attribute JRamSchemaObjImport.
	 */
	String getOptionalJRamSchemaObjImport();

	/**
	 *	Get the optional String attribute JXMsgSchemaImport.
	 *
	 *	@return	The optional String attribute JXMsgSchemaImport.
	 */
	String getOptionalJXMsgSchemaImport();

	/**
	 *	Get the optional String attribute JXMsgSchemaFormatters.
	 *
	 *	@return	The optional String attribute JXMsgSchemaFormatters.
	 */
	String getOptionalJXMsgSchemaFormatters();

	/**
	 *	Get the optional String attribute JXMsgClientSchemaImport.
	 *
	 *	@return	The optional String attribute JXMsgClientSchemaImport.
	 */
	String getOptionalJXMsgClientSchemaImport();

	/**
	 *	Get the optional String attribute JXMsgClientSchemaBody.
	 *
	 *	@return	The optional String attribute JXMsgClientSchemaBody.
	 */
	String getOptionalJXMsgClientSchemaBody();

	/**
	 *	Get the optional String attribute JXMsgRqstSchemaBody.
	 *
	 *	@return	The optional String attribute JXMsgRqstSchemaBody.
	 */
	String getOptionalJXMsgRqstSchemaBody();

	/**
	 *	Get the optional String attribute JXMsgRqstSchemaImport.
	 *
	 *	@return	The optional String attribute JXMsgRqstSchemaImport.
	 */
	String getOptionalJXMsgRqstSchemaImport();

	/**
	 *	Get the optional String attribute JXMsgRqstSchemaWireParsers.
	 *
	 *	@return	The optional String attribute JXMsgRqstSchemaWireParsers.
	 */
	String getOptionalJXMsgRqstSchemaWireParsers();

	/**
	 *	Get the optional String attribute JXMsgRqstSchemaXsdSpec.
	 *
	 *	@return	The optional String attribute JXMsgRqstSchemaXsdSpec.
	 */
	String getOptionalJXMsgRqstSchemaXsdSpec();

	/**
	 *	Get the optional String attribute JXMsgRqstSchemaXsdElementList.
	 *
	 *	@return	The optional String attribute JXMsgRqstSchemaXsdElementList.
	 */
	String getOptionalJXMsgRqstSchemaXsdElementList();

	/**
	 *	Get the optional String attribute JXMsgRspnSchemaBody.
	 *
	 *	@return	The optional String attribute JXMsgRspnSchemaBody.
	 */
	String getOptionalJXMsgRspnSchemaBody();

	/**
	 *	Get the optional String attribute JXMsgRspnSchemaImport.
	 *
	 *	@return	The optional String attribute JXMsgRspnSchemaImport.
	 */
	String getOptionalJXMsgRspnSchemaImport();

	/**
	 *	Get the optional String attribute JXMsgRspnSchemaWireParsers.
	 *
	 *	@return	The optional String attribute JXMsgRspnSchemaWireParsers.
	 */
	String getOptionalJXMsgRspnSchemaWireParsers();

	/**
	 *	Get the optional String attribute JXMsgRspnSchemaXsdElementList.
	 *
	 *	@return	The optional String attribute JXMsgRspnSchemaXsdElementList.
	 */
	String getOptionalJXMsgRspnSchemaXsdElementList();

	/**
	 *	Get the optional String attribute JXMsgRspnSchemaXsdSpec.
	 *
	 *	@return	The optional String attribute JXMsgRspnSchemaXsdSpec.
	 */
	String getOptionalJXMsgRspnSchemaXsdSpec();

	/**
	 *	Get the optional String attribute CppSchemaObjInclude.
	 *
	 *	@return	The optional String attribute CppSchemaObjInclude.
	 */
	String getOptionalCppSchemaObjInclude();

	/**
	 *	Get the optional String attribute CppSchemaObjInterface.
	 *
	 *	@return	The optional String attribute CppSchemaObjInterface.
	 */
	String getOptionalCppSchemaObjInterface();

	/**
	 *	Get the optional String attribute CppSchemaObjMembers.
	 *
	 *	@return	The optional String attribute CppSchemaObjMembers.
	 */
	String getOptionalCppSchemaObjMembers();

	/**
	 *	Get the optional String attribute CppSchemaObjImplementation.
	 *
	 *	@return	The optional String attribute CppSchemaObjImplementation.
	 */
	String getOptionalCppSchemaObjImplementation();

	/**
	 *	Get the optional String attribute CppDb2LUWSchemaObjMembers.
	 *
	 *	@return	The optional String attribute CppDb2LUWSchemaObjMembers.
	 */
	String getOptionalCppDb2LUWSchemaObjMembers();

	/**
	 *	Get the optional String attribute CppDb2LUWSchemaObjImpl.
	 *
	 *	@return	The optional String attribute CppDb2LUWSchemaObjImpl.
	 */
	String getOptionalCppDb2LUWSchemaObjImpl();

	/**
	 *	Get the optional String attribute CppDb2LUWSchemaObjInclude.
	 *
	 *	@return	The optional String attribute CppDb2LUWSchemaObjInclude.
	 */
	String getOptionalCppDb2LUWSchemaObjInclude();

	/**
	 *	Get the optional String attribute CppMSSqlSchemaObjMembers.
	 *
	 *	@return	The optional String attribute CppMSSqlSchemaObjMembers.
	 */
	String getOptionalCppMSSqlSchemaObjMembers();

	/**
	 *	Get the optional String attribute CppMSSqlSchemaObjImpl.
	 *
	 *	@return	The optional String attribute CppMSSqlSchemaObjImpl.
	 */
	String getOptionalCppMSSqlSchemaObjImpl();

	/**
	 *	Get the optional String attribute CppMSSqlSchemaObjInclude.
	 *
	 *	@return	The optional String attribute CppMSSqlSchemaObjInclude.
	 */
	String getOptionalCppMSSqlSchemaObjInclude();

	/**
	 *	Get the optional String attribute CppMySqlSchemaObjMembers.
	 *
	 *	@return	The optional String attribute CppMySqlSchemaObjMembers.
	 */
	String getOptionalCppMySqlSchemaObjMembers();

	/**
	 *	Get the optional String attribute CppMySqlSchemaObjImpl.
	 *
	 *	@return	The optional String attribute CppMySqlSchemaObjImpl.
	 */
	String getOptionalCppMySqlSchemaObjImpl();

	/**
	 *	Get the optional String attribute CppMySqlSchemaObjInclude.
	 *
	 *	@return	The optional String attribute CppMySqlSchemaObjInclude.
	 */
	String getOptionalCppMySqlSchemaObjInclude();

	/**
	 *	Get the optional String attribute CppOracleSchemaObjMembers.
	 *
	 *	@return	The optional String attribute CppOracleSchemaObjMembers.
	 */
	String getOptionalCppOracleSchemaObjMembers();

	/**
	 *	Get the optional String attribute CppOracleSchemaObjImpl.
	 *
	 *	@return	The optional String attribute CppOracleSchemaObjImpl.
	 */
	String getOptionalCppOracleSchemaObjImpl();

	/**
	 *	Get the optional String attribute CppOracleSchemaObjInclude.
	 *
	 *	@return	The optional String attribute CppOracleSchemaObjInclude.
	 */
	String getOptionalCppOracleSchemaObjInclude();

	/**
	 *	Get the optional String attribute CppPgSqlSchemaObjMembers.
	 *
	 *	@return	The optional String attribute CppPgSqlSchemaObjMembers.
	 */
	String getOptionalCppPgSqlSchemaObjMembers();

	/**
	 *	Get the optional String attribute CppPgSqlSchemaObjImpl.
	 *
	 *	@return	The optional String attribute CppPgSqlSchemaObjImpl.
	 */
	String getOptionalCppPgSqlSchemaObjImpl();

	/**
	 *	Get the optional String attribute CppPgSqlSchemaObjInclude.
	 *
	 *	@return	The optional String attribute CppPgSqlSchemaObjInclude.
	 */
	String getOptionalCppPgSqlSchemaObjInclude();

	/**
	 *	Get the optional String attribute CppRamSchemaObjMembers.
	 *
	 *	@return	The optional String attribute CppRamSchemaObjMembers.
	 */
	String getOptionalCppRamSchemaObjMembers();

	/**
	 *	Get the optional String attribute CppRamSchemaObjImpl.
	 *
	 *	@return	The optional String attribute CppRamSchemaObjImpl.
	 */
	String getOptionalCppRamSchemaObjImpl();

	/**
	 *	Get the optional String attribute CppRamSchemaObjInclude.
	 *
	 *	@return	The optional String attribute CppRamSchemaObjInclude.
	 */
	String getOptionalCppRamSchemaObjInclude();

	/**
	 *	Get the optional String attribute CppXMsgSchemaInclude.
	 *
	 *	@return	The optional String attribute CppXMsgSchemaInclude.
	 */
	String getOptionalCppXMsgSchemaInclude();

	/**
	 *	Get the optional String attribute CppXMsgSchemaFormatters.
	 *
	 *	@return	The optional String attribute CppXMsgSchemaFormatters.
	 */
	String getOptionalCppXMsgSchemaFormatters();

	/**
	 *	Get the optional String attribute CppXMsgClientSchemaInclude.
	 *
	 *	@return	The optional String attribute CppXMsgClientSchemaInclude.
	 */
	String getOptionalCppXMsgClientSchemaInclude();

	/**
	 *	Get the optional String attribute CppXMsgClientSchemaBody.
	 *
	 *	@return	The optional String attribute CppXMsgClientSchemaBody.
	 */
	String getOptionalCppXMsgClientSchemaBody();

	/**
	 *	Get the optional String attribute CppXMsgRqstSchemaBody.
	 *
	 *	@return	The optional String attribute CppXMsgRqstSchemaBody.
	 */
	String getOptionalCppXMsgRqstSchemaBody();

	/**
	 *	Get the optional String attribute CppXMsgRqstSchemaInclude.
	 *
	 *	@return	The optional String attribute CppXMsgRqstSchemaInclude.
	 */
	String getOptionalCppXMsgRqstSchemaInclude();

	/**
	 *	Get the optional String attribute CppXMsgRqstSchemaWireParsers.
	 *
	 *	@return	The optional String attribute CppXMsgRqstSchemaWireParsers.
	 */
	String getOptionalCppXMsgRqstSchemaWireParsers();

	/**
	 *	Get the optional String attribute CppXMsgRqstSchemaXsdSpec.
	 *
	 *	@return	The optional String attribute CppXMsgRqstSchemaXsdSpec.
	 */
	String getOptionalCppXMsgRqstSchemaXsdSpec();

	/**
	 *	Get the optional String attribute CppXMsgRqstSchemaXsdElementList.
	 *
	 *	@return	The optional String attribute CppXMsgRqstSchemaXsdElementList.
	 */
	String getOptionalCppXMsgRqstSchemaXsdElementList();

	/**
	 *	Get the optional String attribute CppXMsgRspnSchemaBody.
	 *
	 *	@return	The optional String attribute CppXMsgRspnSchemaBody.
	 */
	String getOptionalCppXMsgRspnSchemaBody();

	/**
	 *	Get the optional String attribute CppXMsgRspnSchemaInclude.
	 *
	 *	@return	The optional String attribute CppXMsgRspnSchemaInclude.
	 */
	String getOptionalCppXMsgRspnSchemaInclude();

	/**
	 *	Get the optional String attribute CppXMsgRspnSchemaWireParsers.
	 *
	 *	@return	The optional String attribute CppXMsgRspnSchemaWireParsers.
	 */
	String getOptionalCppXMsgRspnSchemaWireParsers();

	/**
	 *	Get the optional String attribute CppXMsgRspnSchemaXsdElementList.
	 *
	 *	@return	The optional String attribute CppXMsgRspnSchemaXsdElementList.
	 */
	String getOptionalCppXMsgRspnSchemaXsdElementList();

	/**
	 *	Get the optional String attribute CppXMsgRspnSchemaXsdSpec.
	 *
	 *	@return	The optional String attribute CppXMsgRspnSchemaXsdSpec.
	 */
	String getOptionalCppXMsgRspnSchemaXsdSpec();

	/**
	 *	Get the optional String attribute HppSchemaObjInclude.
	 *
	 *	@return	The optional String attribute HppSchemaObjInclude.
	 */
	String getOptionalHppSchemaObjInclude();

	/**
	 *	Get the optional String attribute HppSchemaObjInterface.
	 *
	 *	@return	The optional String attribute HppSchemaObjInterface.
	 */
	String getOptionalHppSchemaObjInterface();

	/**
	 *	Get the optional String attribute HppSchemaObjMembers.
	 *
	 *	@return	The optional String attribute HppSchemaObjMembers.
	 */
	String getOptionalHppSchemaObjMembers();

	/**
	 *	Get the optional String attribute HppSchemaObjImplementation.
	 *
	 *	@return	The optional String attribute HppSchemaObjImplementation.
	 */
	String getOptionalHppSchemaObjImplementation();

	/**
	 *	Get the optional String attribute HppDb2LUWSchemaObjMembers.
	 *
	 *	@return	The optional String attribute HppDb2LUWSchemaObjMembers.
	 */
	String getOptionalHppDb2LUWSchemaObjMembers();

	/**
	 *	Get the optional String attribute HppDb2LUWSchemaObjImpl.
	 *
	 *	@return	The optional String attribute HppDb2LUWSchemaObjImpl.
	 */
	String getOptionalHppDb2LUWSchemaObjImpl();

	/**
	 *	Get the optional String attribute HppDb2LUWSchemaObjInclude.
	 *
	 *	@return	The optional String attribute HppDb2LUWSchemaObjInclude.
	 */
	String getOptionalHppDb2LUWSchemaObjInclude();

	/**
	 *	Get the optional String attribute HppMSSqlSchemaObjMembers.
	 *
	 *	@return	The optional String attribute HppMSSqlSchemaObjMembers.
	 */
	String getOptionalHppMSSqlSchemaObjMembers();

	/**
	 *	Get the optional String attribute HppMSSqlSchemaObjImpl.
	 *
	 *	@return	The optional String attribute HppMSSqlSchemaObjImpl.
	 */
	String getOptionalHppMSSqlSchemaObjImpl();

	/**
	 *	Get the optional String attribute HppMSSqlSchemaObjInclude.
	 *
	 *	@return	The optional String attribute HppMSSqlSchemaObjInclude.
	 */
	String getOptionalHppMSSqlSchemaObjInclude();

	/**
	 *	Get the optional String attribute HppMySqlSchemaObjMembers.
	 *
	 *	@return	The optional String attribute HppMySqlSchemaObjMembers.
	 */
	String getOptionalHppMySqlSchemaObjMembers();

	/**
	 *	Get the optional String attribute HppMySqlSchemaObjImpl.
	 *
	 *	@return	The optional String attribute HppMySqlSchemaObjImpl.
	 */
	String getOptionalHppMySqlSchemaObjImpl();

	/**
	 *	Get the optional String attribute HppMySqlSchemaObjInclude.
	 *
	 *	@return	The optional String attribute HppMySqlSchemaObjInclude.
	 */
	String getOptionalHppMySqlSchemaObjInclude();

	/**
	 *	Get the optional String attribute HppOracleSchemaObjMembers.
	 *
	 *	@return	The optional String attribute HppOracleSchemaObjMembers.
	 */
	String getOptionalHppOracleSchemaObjMembers();

	/**
	 *	Get the optional String attribute HppOracleSchemaObjImpl.
	 *
	 *	@return	The optional String attribute HppOracleSchemaObjImpl.
	 */
	String getOptionalHppOracleSchemaObjImpl();

	/**
	 *	Get the optional String attribute HppOracleSchemaObjInclude.
	 *
	 *	@return	The optional String attribute HppOracleSchemaObjInclude.
	 */
	String getOptionalHppOracleSchemaObjInclude();

	/**
	 *	Get the optional String attribute HppPgSqlSchemaObjMembers.
	 *
	 *	@return	The optional String attribute HppPgSqlSchemaObjMembers.
	 */
	String getOptionalHppPgSqlSchemaObjMembers();

	/**
	 *	Get the optional String attribute HppPgSqlSchemaObjImpl.
	 *
	 *	@return	The optional String attribute HppPgSqlSchemaObjImpl.
	 */
	String getOptionalHppPgSqlSchemaObjImpl();

	/**
	 *	Get the optional String attribute HppPgSqlSchemaObjInclude.
	 *
	 *	@return	The optional String attribute HppPgSqlSchemaObjInclude.
	 */
	String getOptionalHppPgSqlSchemaObjInclude();

	/**
	 *	Get the optional String attribute HppRamSchemaObjMembers.
	 *
	 *	@return	The optional String attribute HppRamSchemaObjMembers.
	 */
	String getOptionalHppRamSchemaObjMembers();

	/**
	 *	Get the optional String attribute HppRamSchemaObjImpl.
	 *
	 *	@return	The optional String attribute HppRamSchemaObjImpl.
	 */
	String getOptionalHppRamSchemaObjImpl();

	/**
	 *	Get the optional String attribute HppRamSchemaObjInclude.
	 *
	 *	@return	The optional String attribute HppRamSchemaObjInclude.
	 */
	String getOptionalHppRamSchemaObjInclude();

	/**
	 *	Get the optional String attribute HppXMsgSchemaInclude.
	 *
	 *	@return	The optional String attribute HppXMsgSchemaInclude.
	 */
	String getOptionalHppXMsgSchemaInclude();

	/**
	 *	Get the optional String attribute HppXMsgSchemaFormatters.
	 *
	 *	@return	The optional String attribute HppXMsgSchemaFormatters.
	 */
	String getOptionalHppXMsgSchemaFormatters();

	/**
	 *	Get the optional String attribute HppXMsgClientSchemaInclude.
	 *
	 *	@return	The optional String attribute HppXMsgClientSchemaInclude.
	 */
	String getOptionalHppXMsgClientSchemaInclude();

	/**
	 *	Get the optional String attribute HppXMsgClientSchemaBody.
	 *
	 *	@return	The optional String attribute HppXMsgClientSchemaBody.
	 */
	String getOptionalHppXMsgClientSchemaBody();

	/**
	 *	Get the optional String attribute HppXMsgRqstSchemaBody.
	 *
	 *	@return	The optional String attribute HppXMsgRqstSchemaBody.
	 */
	String getOptionalHppXMsgRqstSchemaBody();

	/**
	 *	Get the optional String attribute HppXMsgRqstSchemaInclude.
	 *
	 *	@return	The optional String attribute HppXMsgRqstSchemaInclude.
	 */
	String getOptionalHppXMsgRqstSchemaInclude();

	/**
	 *	Get the optional String attribute HppXMsgRqstSchemaWireParsers.
	 *
	 *	@return	The optional String attribute HppXMsgRqstSchemaWireParsers.
	 */
	String getOptionalHppXMsgRqstSchemaWireParsers();

	/**
	 *	Get the optional String attribute HppXMsgRqstSchemaXsdSpec.
	 *
	 *	@return	The optional String attribute HppXMsgRqstSchemaXsdSpec.
	 */
	String getOptionalHppXMsgRqstSchemaXsdSpec();

	/**
	 *	Get the optional String attribute HppXMsgRqstSchemaXsdElementList.
	 *
	 *	@return	The optional String attribute HppXMsgRqstSchemaXsdElementList.
	 */
	String getOptionalHppXMsgRqstSchemaXsdElementList();

	/**
	 *	Get the optional String attribute HppXMsgRspnSchemaBody.
	 *
	 *	@return	The optional String attribute HppXMsgRspnSchemaBody.
	 */
	String getOptionalHppXMsgRspnSchemaBody();

	/**
	 *	Get the optional String attribute HppXMsgRspnSchemaInclude.
	 *
	 *	@return	The optional String attribute HppXMsgRspnSchemaInclude.
	 */
	String getOptionalHppXMsgRspnSchemaInclude();

	/**
	 *	Get the optional String attribute HppXMsgRspnSchemaWireParsers.
	 *
	 *	@return	The optional String attribute HppXMsgRspnSchemaWireParsers.
	 */
	String getOptionalHppXMsgRspnSchemaWireParsers();

	/**
	 *	Get the optional String attribute HppXMsgRspnSchemaXsdElementList.
	 *
	 *	@return	The optional String attribute HppXMsgRspnSchemaXsdElementList.
	 */
	String getOptionalHppXMsgRspnSchemaXsdElementList();

	/**
	 *	Get the optional String attribute HppXMsgRspnSchemaXsdSpec.
	 *
	 *	@return	The optional String attribute HppXMsgRspnSchemaXsdSpec.
	 */
	String getOptionalHppXMsgRspnSchemaXsdSpec();

	/**
	 *	Get the optional String attribute CsSchemaObjUsing.
	 *
	 *	@return	The optional String attribute CsSchemaObjUsing.
	 */
	String getOptionalCsSchemaObjUsing();

	/**
	 *	Get the optional String attribute CsSchemaObjInterface.
	 *
	 *	@return	The optional String attribute CsSchemaObjInterface.
	 */
	String getOptionalCsSchemaObjInterface();

	/**
	 *	Get the optional String attribute CsSchemaObjMembers.
	 *
	 *	@return	The optional String attribute CsSchemaObjMembers.
	 */
	String getOptionalCsSchemaObjMembers();

	/**
	 *	Get the optional String attribute CsSchemaObjImplementation.
	 *
	 *	@return	The optional String attribute CsSchemaObjImplementation.
	 */
	String getOptionalCsSchemaObjImplementation();

	/**
	 *	Get the optional String attribute CsDb2LUWSchemaObjMembers.
	 *
	 *	@return	The optional String attribute CsDb2LUWSchemaObjMembers.
	 */
	String getOptionalCsDb2LUWSchemaObjMembers();

	/**
	 *	Get the optional String attribute CsDb2LUWSchemaObjImpl.
	 *
	 *	@return	The optional String attribute CsDb2LUWSchemaObjImpl.
	 */
	String getOptionalCsDb2LUWSchemaObjImpl();

	/**
	 *	Get the optional String attribute CsDb2LUWSchemaObjUsing.
	 *
	 *	@return	The optional String attribute CsDb2LUWSchemaObjUsing.
	 */
	String getOptionalCsDb2LUWSchemaObjUsing();

	/**
	 *	Get the optional String attribute CsMSSqlSchemaObjMembers.
	 *
	 *	@return	The optional String attribute CsMSSqlSchemaObjMembers.
	 */
	String getOptionalCsMSSqlSchemaObjMembers();

	/**
	 *	Get the optional String attribute CsMSSqlSchemaObjImpl.
	 *
	 *	@return	The optional String attribute CsMSSqlSchemaObjImpl.
	 */
	String getOptionalCsMSSqlSchemaObjImpl();

	/**
	 *	Get the optional String attribute CsMSSqlSchemaObjUsing.
	 *
	 *	@return	The optional String attribute CsMSSqlSchemaObjUsing.
	 */
	String getOptionalCsMSSqlSchemaObjUsing();

	/**
	 *	Get the optional String attribute CsMySqlSchemaObjMembers.
	 *
	 *	@return	The optional String attribute CsMySqlSchemaObjMembers.
	 */
	String getOptionalCsMySqlSchemaObjMembers();

	/**
	 *	Get the optional String attribute CsMySqlSchemaObjImpl.
	 *
	 *	@return	The optional String attribute CsMySqlSchemaObjImpl.
	 */
	String getOptionalCsMySqlSchemaObjImpl();

	/**
	 *	Get the optional String attribute CsMySqlSchemaObjUsing.
	 *
	 *	@return	The optional String attribute CsMySqlSchemaObjUsing.
	 */
	String getOptionalCsMySqlSchemaObjUsing();

	/**
	 *	Get the optional String attribute CsOracleSchemaObjMembers.
	 *
	 *	@return	The optional String attribute CsOracleSchemaObjMembers.
	 */
	String getOptionalCsOracleSchemaObjMembers();

	/**
	 *	Get the optional String attribute CsOracleSchemaObjImpl.
	 *
	 *	@return	The optional String attribute CsOracleSchemaObjImpl.
	 */
	String getOptionalCsOracleSchemaObjImpl();

	/**
	 *	Get the optional String attribute CsOracleSchemaObjUsing.
	 *
	 *	@return	The optional String attribute CsOracleSchemaObjUsing.
	 */
	String getOptionalCsOracleSchemaObjUsing();

	/**
	 *	Get the optional String attribute CsPgSqlSchemaObjMembers.
	 *
	 *	@return	The optional String attribute CsPgSqlSchemaObjMembers.
	 */
	String getOptionalCsPgSqlSchemaObjMembers();

	/**
	 *	Get the optional String attribute CsPgSqlSchemaObjImpl.
	 *
	 *	@return	The optional String attribute CsPgSqlSchemaObjImpl.
	 */
	String getOptionalCsPgSqlSchemaObjImpl();

	/**
	 *	Get the optional String attribute CsPgSqlSchemaObjUsing.
	 *
	 *	@return	The optional String attribute CsPgSqlSchemaObjUsing.
	 */
	String getOptionalCsPgSqlSchemaObjUsing();

	/**
	 *	Get the optional String attribute CsRamSchemaObjMembers.
	 *
	 *	@return	The optional String attribute CsRamSchemaObjMembers.
	 */
	String getOptionalCsRamSchemaObjMembers();

	/**
	 *	Get the optional String attribute CsRamSchemaObjImpl.
	 *
	 *	@return	The optional String attribute CsRamSchemaObjImpl.
	 */
	String getOptionalCsRamSchemaObjImpl();

	/**
	 *	Get the optional String attribute CsRamSchemaObjUsing.
	 *
	 *	@return	The optional String attribute CsRamSchemaObjUsing.
	 */
	String getOptionalCsRamSchemaObjUsing();

	/**
	 *	Get the optional String attribute CsXMsgSchemaUsing.
	 *
	 *	@return	The optional String attribute CsXMsgSchemaUsing.
	 */
	String getOptionalCsXMsgSchemaUsing();

	/**
	 *	Get the optional String attribute CsXMsgSchemaFormatters.
	 *
	 *	@return	The optional String attribute CsXMsgSchemaFormatters.
	 */
	String getOptionalCsXMsgSchemaFormatters();

	/**
	 *	Get the optional String attribute CsXMsgClientSchemaUsing.
	 *
	 *	@return	The optional String attribute CsXMsgClientSchemaUsing.
	 */
	String getOptionalCsXMsgClientSchemaUsing();

	/**
	 *	Get the optional String attribute CsXMsgClientSchemaBody.
	 *
	 *	@return	The optional String attribute CsXMsgClientSchemaBody.
	 */
	String getOptionalCsXMsgClientSchemaBody();

	/**
	 *	Get the optional String attribute CsXMsgRqstSchemaBody.
	 *
	 *	@return	The optional String attribute CsXMsgRqstSchemaBody.
	 */
	String getOptionalCsXMsgRqstSchemaBody();

	/**
	 *	Get the optional String attribute CsXMsgRqstSchemaUsing.
	 *
	 *	@return	The optional String attribute CsXMsgRqstSchemaUsing.
	 */
	String getOptionalCsXMsgRqstSchemaUsing();

	/**
	 *	Get the optional String attribute CsXMsgRqstSchemaWireParsers.
	 *
	 *	@return	The optional String attribute CsXMsgRqstSchemaWireParsers.
	 */
	String getOptionalCsXMsgRqstSchemaWireParsers();

	/**
	 *	Get the optional String attribute CsXMsgRqstSchemaXsdSpec.
	 *
	 *	@return	The optional String attribute CsXMsgRqstSchemaXsdSpec.
	 */
	String getOptionalCsXMsgRqstSchemaXsdSpec();

	/**
	 *	Get the optional String attribute CsXMsgRqstSchemaXsdElementList.
	 *
	 *	@return	The optional String attribute CsXMsgRqstSchemaXsdElementList.
	 */
	String getOptionalCsXMsgRqstSchemaXsdElementList();

	/**
	 *	Get the optional String attribute CsXMsgRspnSchemaBody.
	 *
	 *	@return	The optional String attribute CsXMsgRspnSchemaBody.
	 */
	String getOptionalCsXMsgRspnSchemaBody();

	/**
	 *	Get the optional String attribute CsXMsgRspnSchemaUsing.
	 *
	 *	@return	The optional String attribute CsXMsgRspnSchemaUsing.
	 */
	String getOptionalCsXMsgRspnSchemaUsing();

	/**
	 *	Get the optional String attribute CsXMsgRspnSchemaWireParsers.
	 *
	 *	@return	The optional String attribute CsXMsgRspnSchemaWireParsers.
	 */
	String getOptionalCsXMsgRspnSchemaWireParsers();

	/**
	 *	Get the optional String attribute CsXMsgRspnSchemaXsdElementList.
	 *
	 *	@return	The optional String attribute CsXMsgRspnSchemaXsdElementList.
	 */
	String getOptionalCsXMsgRspnSchemaXsdElementList();

	/**
	 *	Get the optional String attribute CsXMsgRspnSchemaXsdSpec.
	 *
	 *	@return	The optional String attribute CsXMsgRspnSchemaXsdSpec.
	 */
	String getOptionalCsXMsgRspnSchemaXsdSpec();

	/**
	 *	Get the required ICFBamMinorVersionObj instance referenced by the MinorVersion key.
	 *
	 *	@return	The required ICFBamMinorVersionObj instance referenced by the MinorVersion key.
	 */
	ICFIntMinorVersionObj getRequiredContainerMinorVersion();

	/**
	 *	Get the required ICFIntMinorVersionObj instance referenced by the MinorVersion key.
	 *
	 *	@return	The required ICFIntMinorVersionObj instance referenced by the MinorVersion key.
	 */
	ICFIntMinorVersionObj getRequiredContainerMinorVersion( boolean forceRead );

	/**
	 *	Get the array of optional ICFBamTableObj array of instances referenced by the Tables key.
	 *
	 *	@return	The optional ICFBamTableObj[] array of instances referenced by the Tables key.
	 */
	List<ICFBamTableObj> getOptionalComponentsTables();

	/**
	 *	Get the array of optional ICFBamTableObj array of instances referenced by the Tables key.
	 *
	 *	@return	The optional ICFBamTableObj[] array of instances referenced by the Tables key.
	 */
	List<ICFBamTableObj> getOptionalComponentsTables( boolean forceRead );

	/**
	 *	Get the array of optional ICFBamValueObj array of instances referenced by the Types key.
	 *
	 *	@return	The optional ICFBamValueObj[] array of instances referenced by the Types key.
	 */
	List<ICFBamValueObj> getOptionalComponentsTypes();

	/**
	 *	Get the array of optional ICFBamValueObj array of instances referenced by the Types key.
	 *
	 *	@return	The optional ICFBamValueObj[] array of instances referenced by the Types key.
	 */
	List<ICFBamValueObj> getOptionalComponentsTypes( boolean forceRead );

	/**
	 *	Get the array of optional ICFBamSchemaRefObj array of instances referenced by the SchemaRefs key.
	 *
	 *	@return	The optional ICFBamSchemaRefObj[] array of instances referenced by the SchemaRefs key.
	 */
	List<ICFBamSchemaRefObj> getOptionalComponentsSchemaRefs();

	/**
	 *	Get the array of optional ICFBamSchemaRefObj array of instances referenced by the SchemaRefs key.
	 *
	 *	@return	The optional ICFBamSchemaRefObj[] array of instances referenced by the SchemaRefs key.
	 */
	List<ICFBamSchemaRefObj> getOptionalComponentsSchemaRefs( boolean forceRead );

	/**
	 *	Get the array of optional ICFBamTweakObj array of instances referenced by the Tweaks key.
	 *
	 *	@return	The optional ICFBamTweakObj[] array of instances referenced by the Tweaks key.
	 */
	List<ICFBamTweakObj> getOptionalComponentsTweaks();

	/**
	 *	Get the array of optional ICFBamTweakObj array of instances referenced by the Tweaks key.
	 *
	 *	@return	The optional ICFBamTweakObj[] array of instances referenced by the Tweaks key.
	 */
	List<ICFBamTweakObj> getOptionalComponentsTweaks( boolean forceRead );

	/**
	 *	Get the array of optional ICFBamSchemaRoleObj array of instances referenced by the Roles key.
	 *
	 *	@return	The optional ICFBamSchemaRoleObj[] array of instances referenced by the Roles key.
	 */
	List<ICFBamSchemaRoleObj> getOptionalComponentsRoles();

	/**
	 *	Get the array of optional ICFBamSchemaRoleObj array of instances referenced by the Roles key.
	 *
	 *	@return	The optional ICFBamSchemaRoleObj[] array of instances referenced by the Roles key.
	 */
	List<ICFBamSchemaRoleObj> getOptionalComponentsRoles( boolean forceRead );

	/**
	 *	Get the required ICFBamTenantObj instance referenced by the CTenant key.
	 *
	 *	@return	The required ICFBamTenantObj instance referenced by the CTenant key.
	 */
	ICFSecTenantObj getRequiredOwnerCTenant();

	/**
	 *	Get the required ICFSecTenantObj instance referenced by the CTenant key.
	 *
	 *	@return	The required ICFSecTenantObj instance referenced by the CTenant key.
	 */
	ICFSecTenantObj getRequiredOwnerCTenant( boolean forceRead );

}
