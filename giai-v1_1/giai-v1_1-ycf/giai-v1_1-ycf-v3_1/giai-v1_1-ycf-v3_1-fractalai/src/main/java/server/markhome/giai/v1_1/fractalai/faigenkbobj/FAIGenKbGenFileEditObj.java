/*
 *	server.markhome.giai.v1_1.ycf.v3_1.faikb.faikb - Guided Intelligence Architecture Implementation v1.1 Yorkton Code Fractal 3.1 Custom Fractal Artificial Intelligence Services
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow (mail:mark.sobkow@gmail.com)
 *
 *	These files are part of the Guided Intelligence Architecture Implementation Project GiAI 1.1 Yorkton Code Fractal 3.1 tool used to produce
 *	the data storage repositories that GiAI uses to track and manage world-state information.  The tool produces Java JDK 25 compatible source code
 *	with attention to the restrictions imposed by TeaVM to also produce support for JavaScript based clients. Otherwise, this is a refactoring of the 2.13 code base.
 *	When this version runs successfully and is ready to take over, the old 2.13 code base will be decommissioned.
 *
 *	The initial refactoring and rework of the old CFCore code sees it becoming the fractalai module, with all of the member classes predictably using "FAI" in their
 *	names to distinguish themselves from other code modules when in use by programmers and system implementations base on the new services available.  Only the essence
 *	of CFCore will remain in the logic of how Contexts are constructed in nested call stacks of ScopeDef references and relies on the combination of the name, the table
 *	interface of the current GenDef, and the table interface of the scoping ScopeDef to search for matching invocation candidates during processing of the system.  This
 *	core code will see a bit of modification with the use of an "expects" feature for the GenItem implementations that specify what kind of GenRule is expected by the item
 *	and how to process that particular type of GenItem when encountered.  This in turn will be used to implement a revisioning of the "switch" operative that filters the
 *	candidates found by the possible supported expects clauses, complaining if none of the expects clauses matches the data, and using the expects handler for that
 *	category of information to process the expansion of the switch operative. As the expansion is itself a compiled GelItem or GelItemSequence, it can implement whatever
 *	logic you like. I'm thinking of a highly specialized type of switch statement in the future GEL syntax:
 *
 *		switch Verb case ValueOrNameOfVerbToEvaluate minconfidence m maxcondidence x VerbToFire [case ...] [default VerbToFire]
 *
 *	Similarly, the other common GEL expansion constructs will be enhanced with confidence evaluation:
 *
 *		reference minconfidence m maxconfidence x EvalReferenceVerb nonoverlapping-minconfidence m2 nonoverlapping-maxconfidence x2 EvalReferenceVerb2 [default EvalReferenceVerbDefault]
 *
 *	Generally embedded confidence specifications on individual rules will evaluate the confidence of the current GenDef as specified by the confidence evaluation
 *	specifications for the GenDef in the system. If there is a confidence calculation specified for the rule itself, that value is considered when deciding which
 *	case(s) to fire, and if not, the default confidence calculations for the GenDef's Oid are evaluated to decide which case(s) to fire. Note that at least one of
 *	minconfidence and maxconfidence must be specified in all cases, that minconfidence must be less than or equal to maxconfidence, and that the system groups the
 *	confidence cases by minconfidence, sub-sorted by maxconfidence, and evaluates any qualified expansion firings in that sequence of operation. There is no longer
 *	going to be a presumption of only firing one expansion in response to a rule being triggered.  Personally, I think this is the most powerful Guided Intelligence
 *	Architecture Implementation feature to ever be added since the concept of CFCore was initially proven viable, and, once suitably tuned, highly performant.
 *
 *		minconfidence m maxconfidence x VerbToFire nonoverlapping-minconfidence m2 nonoverlapping-maxconfidence x2 VerbToFire2 [default VerbToFireDefault]
 *
 *	GiAI 1.1 Yorkton Code Fractal 3.1 Custom Fractal Artificial Intelligence Services is an "ethical" project because all of the source code requires that users, developers,
 *	integrators, or distributors of any kind that rely on this code base are required to comply with International Human Rights Treaties as signed on to by Canada and interpreted by our Supreme
 *	Court of Canada, usually through Canadian Charter of Rights cases.  The Canadian Charter of Rights isn't a perfect document, but in combination with our Treaty Agreements and Supreme Court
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
 *	SPDX-License-Identifier: LicenseRef-GiAI-1.1-Ethical-Library-General-Public-License
 */

package server.markhome.giai.v1_1.ycf.v3_1.faikb.faikb;

import java.math.*;
import java.sql.*;
import java.text.*;
import java.util.*;
import server.markhome.giai.v1_1.ycf.v2_13.cflib.cflib.*;
import server.markhome.giai.v1_1.ycf.v2_13.cflib.cflib.xml.*;
import server.markhome.giai.v1_1.ycf.v2_13.cfcore.cfgenkb.*;

public class CFGenKbGenFileEditObj
	extends CFGenKbGenRuleEditObj

	implements ICFGenKbGenFileEditObj
{
	protected ICFGenKbGelExecutableObj optionalComponentsSrcBundleGel;
	protected ICFGenKbGelExecutableObj optionalComponentsBasePackageGel;
	protected ICFGenKbGelExecutableObj optionalComponentsModuleNameGel;
	protected ICFGenKbGelExecutableObj optionalComponentsSubPackageGel;
	protected ICFGenKbGelExecutableObj optionalComponentsExpClassGel;
	protected ICFGenKbGelExecutableObj optionalComponentsExpKeyNameGel;
	protected ICFGenKbGelExecutableObj optionalComponentsExpFileNameGel;

	public CFGenKbGenFileEditObj( ICFGenKbGenFileObj argOrig ) {
		super( argOrig );
	}

	public String getClassCode() {
		return( CFGenKbGenFileObj.CLASS_CODE );
	}

	public String getGenDefName() {
		return( "GenFile" );
	}

	public ICFLibAnyObj getScope() {
		return( super.getScope() );
	}

	public ICFLibAnyObj getObjScope() {
		return( super.getObjScope() );
	}

	public String getObjName() {
		String objName;
		objName = getRequiredName();
		return( objName );
	}

	public ICFLibAnyObj getObjQualifier( Class qualifyingClass ) {
		ICFLibAnyObj container = this;
		if( qualifyingClass != null ) {
			while( container != null ) {
				if( container instanceof ICFGenKbClusterObj ) {
					break;
				}
				else if( container instanceof ICFGenKbTenantObj ) {
					break;
				}
				else if( qualifyingClass.isInstance( container ) ) {
					break;
				}
				container = container.getObjScope();
			}
		}
		else {
			while( container != null ) {
				if( container instanceof ICFGenKbClusterObj ) {
					break;
				}
				else if( container instanceof ICFGenKbTenantObj ) {
					break;
				}
				container = container.getObjScope();
			}
		}
		return( container );
	}

	public ICFLibAnyObj getNamedObject( String objName ) {
		String nextName;
		String remainingName;
		ICFLibAnyObj subObj = null;
		ICFLibAnyObj retObj;
		int nextDot = objName.indexOf( '.' );
		if( nextDot >= 0 ) {
			nextName = objName.substring( 0, nextDot );
			remainingName = objName.substring( nextDot + 1 );
		}
		else {
			nextName = objName;
			remainingName = null;
		}
		if( remainingName == null ) {
			retObj = subObj;
		}
		else if( subObj == null ) {
			retObj = null;
		}
		else {
			retObj = subObj.getNamedObject( remainingName );
		}
		return( retObj );
	}

	public String getObjQualifiedName() {
		String qualName = getObjName();
		ICFLibAnyObj container = getObjScope();
		String containerName;
		while( container != null ) {
			if( container instanceof ICFGenKbClusterObj ) {
				container = null;
			}
			else if( container instanceof ICFGenKbTenantObj ) {
				container = null;
			}
			else {
				containerName = container.getObjName();
				qualName = containerName + "." + qualName;
				container = container.getObjScope();
			}
		}
		return( qualName );
	}

	public ICFGenKbGenItemObj realise() {
		// We realise this so that it's buffer will get copied to orig during realization
		ICFGenKbGenFileObj retobj = getSchema().getGenFileTableObj().realiseGenFile( (ICFGenKbGenFileObj)this );
		return( retobj );
	}

	public void forget() {
		getOrigAsGenFile().forget();
	}

	public ICFGenKbGenItemObj create() {
		copyBuffToOrig();
		ICFGenKbGenFileObj retobj = ((ICFGenKbSchemaObj)getOrigAsGenFile().getSchema()).getGenFileTableObj().createGenFile( getOrigAsGenFile() );
		if( retobj == getOrigAsGenFile() ) {
			copyOrigToBuff();
		}
		return( retobj );
	}

	public CFGenKbGenItemEditObj update() {
		getSchema().getGenFileTableObj().updateGenFile( (ICFGenKbGenFileObj)this );
		return( null );
	}

	public CFGenKbGenItemEditObj deleteInstance() {
		if( getIsNew() ) {
			throw new CFLibUsageException( getClass(), "delete", "Cannot delete a new instance" );
		}
		getSchema().getGenFileTableObj().deleteGenFile( getOrigAsGenFile() );
		return( null );
	}

	public ICFGenKbGenFileTableObj getGenFileTable() {
		return( orig.getSchema().getGenFileTableObj() );
	}

	public ICFGenKbGenFileEditObj getEditAsGenFile() {
		return( (ICFGenKbGenFileEditObj)this );
	}

	public ICFGenKbGenFileObj getOrigAsGenFile() {
		return( (ICFGenKbGenFileObj)orig );
	}

	public CFGenKbGenItemBuff getBuff() {
		if( buff == null ) {
			buff = ((ICFGenKbSchema)getOrigAsGenFile().getSchema().getBackingStore()).getFactoryGenFile().newBuff();
			buff.set( orig.getBuff() );
		}
		return( buff );
	}

	public void setBuff( CFGenKbGenItemBuff value ) {
		if( buff != value ) {
			super.setBuff( value );
		}
	}

	public CFGenKbGenFileBuff getGenFileBuff() {
		return( (CFGenKbGenFileBuff)getBuff() );
	}

	public String getOptionalGenerateOnce() {
		return( getGenFileBuff().getOptionalGenerateOnce() );
	}

	public void setOptionalGenerateOnce( String value ) {
		if( getGenFileBuff().getOptionalGenerateOnce() != value ) {
			getGenFileBuff().setOptionalGenerateOnce( value );
		}
	}

	public String getOptionalSourceBundle() {
		return( getGenFileBuff().getOptionalSourceBundle() );
	}

	public void setOptionalSourceBundle( String value ) {
		if( getGenFileBuff().getOptionalSourceBundle() != value ) {
			getGenFileBuff().setOptionalSourceBundle( value );
		}
	}

	public Long getOptionalSourceBundleTenantId() {
		return( getGenFileBuff().getOptionalSourceBundleTenantId() );
	}

	public Long getOptionalSourceBundleGelCacheId() {
		return( getGenFileBuff().getOptionalSourceBundleGelCacheId() );
	}

	public Long getOptionalSourceBundleGelId() {
		return( getGenFileBuff().getOptionalSourceBundleGelId() );
	}

	public String getOptionalModuleName() {
		return( getGenFileBuff().getOptionalModuleName() );
	}

	public void setOptionalModuleName( String value ) {
		if( getGenFileBuff().getOptionalModuleName() != value ) {
			getGenFileBuff().setOptionalModuleName( value );
		}
	}

	public Long getOptionalModuleNameTenantId() {
		return( getGenFileBuff().getOptionalModuleNameTenantId() );
	}

	public Long getOptionalModuleNameGelCacheId() {
		return( getGenFileBuff().getOptionalModuleNameGelCacheId() );
	}

	public Long getOptionalModuleNameGelId() {
		return( getGenFileBuff().getOptionalModuleNameGelId() );
	}

	public String getOptionalBasePackageName() {
		return( getGenFileBuff().getOptionalBasePackageName() );
	}

	public void setOptionalBasePackageName( String value ) {
		if( getGenFileBuff().getOptionalBasePackageName() != value ) {
			getGenFileBuff().setOptionalBasePackageName( value );
		}
	}

	public Long getOptionalBasePackageTenantId() {
		return( getGenFileBuff().getOptionalBasePackageTenantId() );
	}

	public Long getOptionalBasePackageGelCacheId() {
		return( getGenFileBuff().getOptionalBasePackageGelCacheId() );
	}

	public Long getOptionalBasePackageGelId() {
		return( getGenFileBuff().getOptionalBasePackageGelId() );
	}

	public String getOptionalSubPackageName() {
		return( getGenFileBuff().getOptionalSubPackageName() );
	}

	public void setOptionalSubPackageName( String value ) {
		if( getGenFileBuff().getOptionalSubPackageName() != value ) {
			getGenFileBuff().setOptionalSubPackageName( value );
		}
	}

	public Long getOptionalSubPackageTenantId() {
		return( getGenFileBuff().getOptionalSubPackageTenantId() );
	}

	public Long getOptionalSubPackageGelCacheId() {
		return( getGenFileBuff().getOptionalSubPackageGelCacheId() );
	}

	public Long getOptionalSubPackageGelId() {
		return( getGenFileBuff().getOptionalSubPackageGelId() );
	}

	public String getOptionalExpansionClassName() {
		return( getGenFileBuff().getOptionalExpansionClassName() );
	}

	public void setOptionalExpansionClassName( String value ) {
		if( getGenFileBuff().getOptionalExpansionClassName() != value ) {
			getGenFileBuff().setOptionalExpansionClassName( value );
		}
	}

	public Long getOptionalExpansionClassNameTenantId() {
		return( getGenFileBuff().getOptionalExpansionClassNameTenantId() );
	}

	public Long getOptionalExpansionClassNameGelCacheId() {
		return( getGenFileBuff().getOptionalExpansionClassNameGelCacheId() );
	}

	public Long getOptionalExpansionClassNameGelId() {
		return( getGenFileBuff().getOptionalExpansionClassNameGelId() );
	}

	public String getOptionalExpansionKeyName() {
		return( getGenFileBuff().getOptionalExpansionKeyName() );
	}

	public void setOptionalExpansionKeyName( String value ) {
		if( getGenFileBuff().getOptionalExpansionKeyName() != value ) {
			getGenFileBuff().setOptionalExpansionKeyName( value );
		}
	}

	public Long getOptionalExpansionKeyNameTenantId() {
		return( getGenFileBuff().getOptionalExpansionKeyNameTenantId() );
	}

	public Long getOptionalExpansionKeyNameGelCacheId() {
		return( getGenFileBuff().getOptionalExpansionKeyNameGelCacheId() );
	}

	public Long getOptionalExpansionKeyNameGelId() {
		return( getGenFileBuff().getOptionalExpansionKeyNameGelId() );
	}

	public String getOptionalExpansionFileName() {
		return( getGenFileBuff().getOptionalExpansionFileName() );
	}

	public void setOptionalExpansionFileName( String value ) {
		if( getGenFileBuff().getOptionalExpansionFileName() != value ) {
			getGenFileBuff().setOptionalExpansionFileName( value );
		}
	}

	public Long getOptionalExpansionFileNameTenantId() {
		return( getGenFileBuff().getOptionalExpansionFileNameTenantId() );
	}

	public Long getOptionalExpansionFileNameGelCacheId() {
		return( getGenFileBuff().getOptionalExpansionFileNameGelCacheId() );
	}

	public Long getOptionalExpansionFileNameGelId() {
		return( getGenFileBuff().getOptionalExpansionFileNameGelId() );
	}

	public ICFGenKbGelExecutableObj getOptionalComponentsSrcBundleGel() {
		return( getOptionalComponentsSrcBundleGel( false ) );
	}

	public ICFGenKbGelExecutableObj getOptionalComponentsSrcBundleGel( boolean forceRead ) {
		if( forceRead || ( optionalComponentsSrcBundleGel == null ) ) {
			boolean anyMissing = false;
			if( getGenFileBuff().getOptionalSourceBundleTenantId() == null ) {
				anyMissing = true;
			}
			if( getGenFileBuff().getOptionalSourceBundleGelCacheId() == null ) {
				anyMissing = true;
			}
			if( getGenFileBuff().getOptionalSourceBundleGelId() == null ) {
				anyMissing = true;
			}
			if( ! anyMissing ) {
				ICFGenKbGelExecutableObj obj = ((ICFGenKbSchemaObj)getOrigAsGenFile().getSchema()).getGelExecutableTableObj().readGelExecutableByPIdx( getGenFileBuff().getOptionalSourceBundleTenantId(),
					getGenFileBuff().getOptionalSourceBundleGelCacheId(),
					getGenFileBuff().getOptionalSourceBundleGelId() );
				optionalComponentsSrcBundleGel = obj;
			}
		}
		return( optionalComponentsSrcBundleGel );
	}

	public void setOptionalComponentsSrcBundleGel( ICFGenKbGelExecutableObj value ) {
			if( buff == null ) {
				getGenFileBuff();
			}
			if( value != null ) {
				getGenFileBuff().setOptionalSourceBundleTenantId( value.getRequiredTenantId() );
				getGenFileBuff().setOptionalSourceBundleGelCacheId( value.getRequiredGelCacheId() );
				getGenFileBuff().setOptionalSourceBundleGelId( value.getRequiredGelInstId() );
			}
			else {
				getGenFileBuff().setOptionalSourceBundleTenantId( null );
				getGenFileBuff().setOptionalSourceBundleGelCacheId( null );
				getGenFileBuff().setOptionalSourceBundleGelId( null );
			}
			optionalComponentsSrcBundleGel = value;
	}

	public ICFGenKbGelExecutableObj getOptionalComponentsBasePackageGel() {
		return( getOptionalComponentsBasePackageGel( false ) );
	}

	public ICFGenKbGelExecutableObj getOptionalComponentsBasePackageGel( boolean forceRead ) {
		if( forceRead || ( optionalComponentsBasePackageGel == null ) ) {
			boolean anyMissing = false;
			if( getGenFileBuff().getOptionalBasePackageTenantId() == null ) {
				anyMissing = true;
			}
			if( getGenFileBuff().getOptionalBasePackageGelCacheId() == null ) {
				anyMissing = true;
			}
			if( getGenFileBuff().getOptionalBasePackageGelId() == null ) {
				anyMissing = true;
			}
			if( ! anyMissing ) {
				ICFGenKbGelExecutableObj obj = ((ICFGenKbSchemaObj)getOrigAsGenFile().getSchema()).getGelExecutableTableObj().readGelExecutableByPIdx( getGenFileBuff().getOptionalBasePackageTenantId(),
					getGenFileBuff().getOptionalBasePackageGelCacheId(),
					getGenFileBuff().getOptionalBasePackageGelId() );
				optionalComponentsBasePackageGel = obj;
			}
		}
		return( optionalComponentsBasePackageGel );
	}

	public void setOptionalComponentsBasePackageGel( ICFGenKbGelExecutableObj value ) {
			if( buff == null ) {
				getGenFileBuff();
			}
			if( value != null ) {
				getGenFileBuff().setOptionalBasePackageTenantId( value.getRequiredTenantId() );
				getGenFileBuff().setOptionalBasePackageGelCacheId( value.getRequiredGelCacheId() );
				getGenFileBuff().setOptionalBasePackageGelId( value.getRequiredGelInstId() );
			}
			else {
				getGenFileBuff().setOptionalBasePackageTenantId( null );
				getGenFileBuff().setOptionalBasePackageGelCacheId( null );
				getGenFileBuff().setOptionalBasePackageGelId( null );
			}
			optionalComponentsBasePackageGel = value;
	}

	public ICFGenKbGelExecutableObj getOptionalComponentsModuleNameGel() {
		return( getOptionalComponentsModuleNameGel( false ) );
	}

	public ICFGenKbGelExecutableObj getOptionalComponentsModuleNameGel( boolean forceRead ) {
		if( forceRead || ( optionalComponentsModuleNameGel == null ) ) {
			boolean anyMissing = false;
			if( getGenFileBuff().getOptionalModuleNameTenantId() == null ) {
				anyMissing = true;
			}
			if( getGenFileBuff().getOptionalModuleNameGelCacheId() == null ) {
				anyMissing = true;
			}
			if( getGenFileBuff().getOptionalModuleNameGelId() == null ) {
				anyMissing = true;
			}
			if( ! anyMissing ) {
				ICFGenKbGelExecutableObj obj = ((ICFGenKbSchemaObj)getOrigAsGenFile().getSchema()).getGelExecutableTableObj().readGelExecutableByPIdx( getGenFileBuff().getOptionalModuleNameTenantId(),
					getGenFileBuff().getOptionalModuleNameGelCacheId(),
					getGenFileBuff().getOptionalModuleNameGelId() );
				optionalComponentsModuleNameGel = obj;
			}
		}
		return( optionalComponentsModuleNameGel );
	}

	public void setOptionalComponentsModuleNameGel( ICFGenKbGelExecutableObj value ) {
			if( buff == null ) {
				getGenFileBuff();
			}
			if( value != null ) {
				getGenFileBuff().setOptionalModuleNameTenantId( value.getRequiredTenantId() );
				getGenFileBuff().setOptionalModuleNameGelCacheId( value.getRequiredGelCacheId() );
				getGenFileBuff().setOptionalModuleNameGelId( value.getRequiredGelInstId() );
			}
			else {
				getGenFileBuff().setOptionalModuleNameTenantId( null );
				getGenFileBuff().setOptionalModuleNameGelCacheId( null );
				getGenFileBuff().setOptionalModuleNameGelId( null );
			}
			optionalComponentsModuleNameGel = value;
	}

	public ICFGenKbGelExecutableObj getOptionalComponentsSubPackageGel() {
		return( getOptionalComponentsSubPackageGel( false ) );
	}

	public ICFGenKbGelExecutableObj getOptionalComponentsSubPackageGel( boolean forceRead ) {
		if( forceRead || ( optionalComponentsSubPackageGel == null ) ) {
			boolean anyMissing = false;
			if( getGenFileBuff().getOptionalSubPackageTenantId() == null ) {
				anyMissing = true;
			}
			if( getGenFileBuff().getOptionalSubPackageGelCacheId() == null ) {
				anyMissing = true;
			}
			if( getGenFileBuff().getOptionalSubPackageGelId() == null ) {
				anyMissing = true;
			}
			if( ! anyMissing ) {
				ICFGenKbGelExecutableObj obj = ((ICFGenKbSchemaObj)getOrigAsGenFile().getSchema()).getGelExecutableTableObj().readGelExecutableByPIdx( getGenFileBuff().getOptionalSubPackageTenantId(),
					getGenFileBuff().getOptionalSubPackageGelCacheId(),
					getGenFileBuff().getOptionalSubPackageGelId() );
				optionalComponentsSubPackageGel = obj;
			}
		}
		return( optionalComponentsSubPackageGel );
	}

	public void setOptionalComponentsSubPackageGel( ICFGenKbGelExecutableObj value ) {
			if( buff == null ) {
				getGenFileBuff();
			}
			if( value != null ) {
				getGenFileBuff().setOptionalSubPackageTenantId( value.getRequiredTenantId() );
				getGenFileBuff().setOptionalSubPackageGelCacheId( value.getRequiredGelCacheId() );
				getGenFileBuff().setOptionalSubPackageGelId( value.getRequiredGelInstId() );
			}
			else {
				getGenFileBuff().setOptionalSubPackageTenantId( null );
				getGenFileBuff().setOptionalSubPackageGelCacheId( null );
				getGenFileBuff().setOptionalSubPackageGelId( null );
			}
			optionalComponentsSubPackageGel = value;
	}

	public ICFGenKbGelExecutableObj getOptionalComponentsExpClassGel() {
		return( getOptionalComponentsExpClassGel( false ) );
	}

	public ICFGenKbGelExecutableObj getOptionalComponentsExpClassGel( boolean forceRead ) {
		if( forceRead || ( optionalComponentsExpClassGel == null ) ) {
			boolean anyMissing = false;
			if( getGenFileBuff().getOptionalExpansionClassNameTenantId() == null ) {
				anyMissing = true;
			}
			if( getGenFileBuff().getOptionalExpansionClassNameGelCacheId() == null ) {
				anyMissing = true;
			}
			if( getGenFileBuff().getOptionalExpansionClassNameGelId() == null ) {
				anyMissing = true;
			}
			if( ! anyMissing ) {
				ICFGenKbGelExecutableObj obj = ((ICFGenKbSchemaObj)getOrigAsGenFile().getSchema()).getGelExecutableTableObj().readGelExecutableByPIdx( getGenFileBuff().getOptionalExpansionClassNameTenantId(),
					getGenFileBuff().getOptionalExpansionClassNameGelCacheId(),
					getGenFileBuff().getOptionalExpansionClassNameGelId() );
				optionalComponentsExpClassGel = obj;
			}
		}
		return( optionalComponentsExpClassGel );
	}

	public void setOptionalComponentsExpClassGel( ICFGenKbGelExecutableObj value ) {
			if( buff == null ) {
				getGenFileBuff();
			}
			if( value != null ) {
				getGenFileBuff().setOptionalExpansionClassNameTenantId( value.getRequiredTenantId() );
				getGenFileBuff().setOptionalExpansionClassNameGelCacheId( value.getRequiredGelCacheId() );
				getGenFileBuff().setOptionalExpansionClassNameGelId( value.getRequiredGelInstId() );
			}
			else {
				getGenFileBuff().setOptionalExpansionClassNameTenantId( null );
				getGenFileBuff().setOptionalExpansionClassNameGelCacheId( null );
				getGenFileBuff().setOptionalExpansionClassNameGelId( null );
			}
			optionalComponentsExpClassGel = value;
	}

	public ICFGenKbGelExecutableObj getOptionalComponentsExpKeyNameGel() {
		return( getOptionalComponentsExpKeyNameGel( false ) );
	}

	public ICFGenKbGelExecutableObj getOptionalComponentsExpKeyNameGel( boolean forceRead ) {
		if( forceRead || ( optionalComponentsExpKeyNameGel == null ) ) {
			boolean anyMissing = false;
			if( getGenFileBuff().getOptionalExpansionKeyNameTenantId() == null ) {
				anyMissing = true;
			}
			if( getGenFileBuff().getOptionalExpansionKeyNameGelCacheId() == null ) {
				anyMissing = true;
			}
			if( getGenFileBuff().getOptionalExpansionKeyNameGelId() == null ) {
				anyMissing = true;
			}
			if( ! anyMissing ) {
				ICFGenKbGelExecutableObj obj = ((ICFGenKbSchemaObj)getOrigAsGenFile().getSchema()).getGelExecutableTableObj().readGelExecutableByPIdx( getGenFileBuff().getOptionalExpansionKeyNameTenantId(),
					getGenFileBuff().getOptionalExpansionKeyNameGelCacheId(),
					getGenFileBuff().getOptionalExpansionKeyNameGelId() );
				optionalComponentsExpKeyNameGel = obj;
			}
		}
		return( optionalComponentsExpKeyNameGel );
	}

	public void setOptionalComponentsExpKeyNameGel( ICFGenKbGelExecutableObj value ) {
			if( buff == null ) {
				getGenFileBuff();
			}
			if( value != null ) {
				getGenFileBuff().setOptionalExpansionKeyNameTenantId( value.getRequiredTenantId() );
				getGenFileBuff().setOptionalExpansionKeyNameGelCacheId( value.getRequiredGelCacheId() );
				getGenFileBuff().setOptionalExpansionKeyNameGelId( value.getRequiredGelInstId() );
			}
			else {
				getGenFileBuff().setOptionalExpansionKeyNameTenantId( null );
				getGenFileBuff().setOptionalExpansionKeyNameGelCacheId( null );
				getGenFileBuff().setOptionalExpansionKeyNameGelId( null );
			}
			optionalComponentsExpKeyNameGel = value;
	}

	public ICFGenKbGelExecutableObj getOptionalComponentsExpFileNameGel() {
		return( getOptionalComponentsExpFileNameGel( false ) );
	}

	public ICFGenKbGelExecutableObj getOptionalComponentsExpFileNameGel( boolean forceRead ) {
		if( forceRead || ( optionalComponentsExpFileNameGel == null ) ) {
			boolean anyMissing = false;
			if( getGenFileBuff().getOptionalExpansionFileNameTenantId() == null ) {
				anyMissing = true;
			}
			if( getGenFileBuff().getOptionalExpansionFileNameGelCacheId() == null ) {
				anyMissing = true;
			}
			if( getGenFileBuff().getOptionalExpansionFileNameGelId() == null ) {
				anyMissing = true;
			}
			if( ! anyMissing ) {
				ICFGenKbGelExecutableObj obj = ((ICFGenKbSchemaObj)getOrigAsGenFile().getSchema()).getGelExecutableTableObj().readGelExecutableByPIdx( getGenFileBuff().getOptionalExpansionFileNameTenantId(),
					getGenFileBuff().getOptionalExpansionFileNameGelCacheId(),
					getGenFileBuff().getOptionalExpansionFileNameGelId() );
				optionalComponentsExpFileNameGel = obj;
			}
		}
		return( optionalComponentsExpFileNameGel );
	}

	public void setOptionalComponentsExpFileNameGel( ICFGenKbGelExecutableObj value ) {
			if( buff == null ) {
				getGenFileBuff();
			}
			if( value != null ) {
				getGenFileBuff().setOptionalExpansionFileNameTenantId( value.getRequiredTenantId() );
				getGenFileBuff().setOptionalExpansionFileNameGelCacheId( value.getRequiredGelCacheId() );
				getGenFileBuff().setOptionalExpansionFileNameGelId( value.getRequiredGelInstId() );
			}
			else {
				getGenFileBuff().setOptionalExpansionFileNameTenantId( null );
				getGenFileBuff().setOptionalExpansionFileNameGelCacheId( null );
				getGenFileBuff().setOptionalExpansionFileNameGelId( null );
			}
			optionalComponentsExpFileNameGel = value;
	}

	public void copyBuffToOrig() {
		CFGenKbGenFileBuff origBuff = getOrigAsGenFile().getGenFileBuff();
		CFGenKbGenFileBuff myBuff = getGenFileBuff();
		origBuff.set( myBuff );
	}

	public void copyOrigToBuff() {
		CFGenKbGenFileBuff origBuff = getOrigAsGenFile().getGenFileBuff();
		CFGenKbGenFileBuff myBuff = getGenFileBuff();
		myBuff.set( origBuff );
	}
}fcgenkbobj;
