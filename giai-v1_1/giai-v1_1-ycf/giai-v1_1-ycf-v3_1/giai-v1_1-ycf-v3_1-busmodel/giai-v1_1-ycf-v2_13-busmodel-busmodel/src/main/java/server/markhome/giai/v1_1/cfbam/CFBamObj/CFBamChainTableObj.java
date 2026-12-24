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
import server.markhome.giai.v1_1.ycf.v2_13.cflib.cflib.*;
import server.markhome.giai.v1_1.ycf.v2_13.cflib.cflib.xml.*;
import server.markhome.giai.v1_1.ycf.v2_13.cfsec.cfsec.*;
import server.markhome.giai.v1_1.ycf.v2_13.cfint.cfint.*;
import server.markhome.giai.v1_1.ycf.v2_13.cfsec.cfsecobj.*;
import server.markhome.giai.v1_1.ycf.v2_13.cfint.cfintobj.*;
import server.markhome.giai.v1_1.ycf.v2_13.cfbam.cfbam.*;

public class CFBamChainTableObj
	implements ICFBamChainTableObj
{
	protected ICFBamSchemaObj schema;
	private Map<CFBamChainPKey, ICFBamChainObj> members;
	private Map<CFBamChainPKey, ICFBamChainObj> allChain;
	private Map< CFBamChainByTenantIdxKey,
		Map<CFBamChainPKey, ICFBamChainObj > > indexByTenantIdx;
	private Map< CFBamChainByChainTableIdxKey,
		Map<CFBamChainPKey, ICFBamChainObj > > indexByChainTableIdx;
	private Map< CFBamChainByDefSchemaIdxKey,
		Map<CFBamChainPKey, ICFBamChainObj > > indexByDefSchemaIdx;
	private Map< CFBamChainByUNameIdxKey,
		ICFBamChainObj > indexByUNameIdx;
	private Map< CFBamChainByPrevRelIdxKey,
		Map<CFBamChainPKey, ICFBamChainObj > > indexByPrevRelIdx;
	private Map< CFBamChainByNextRelIdxKey,
		Map<CFBamChainPKey, ICFBamChainObj > > indexByNextRelIdx;
	public static String TABLE_NAME = "Chain";
	public static String TABLE_DBNAME = "chain_def";

	public CFBamChainTableObj() {
		schema = null;
		members = new HashMap<CFBamChainPKey, ICFBamChainObj>();
		allChain = null;
		indexByTenantIdx = null;
		indexByChainTableIdx = null;
		indexByDefSchemaIdx = null;
		indexByUNameIdx = null;
		indexByPrevRelIdx = null;
		indexByNextRelIdx = null;
	}

	public CFBamChainTableObj( ICFBamSchemaObj argSchema ) {
		schema = (ICFBamSchemaObj)argSchema;
		members = new HashMap<CFBamChainPKey, ICFBamChainObj>();
		allChain = null;
		indexByTenantIdx = null;
		indexByChainTableIdx = null;
		indexByDefSchemaIdx = null;
		indexByUNameIdx = null;
		indexByPrevRelIdx = null;
		indexByNextRelIdx = null;
	}

	public ICFBamSchemaObj getSchema() {
		return( schema );
	}

	public void setSchema( ICFBamSchemaObj value ) {
		schema = (ICFBamSchemaObj)value;
	}

	public String getTableName() {
		return( TABLE_NAME );
	}

	public String getTableDbName() {
		return( TABLE_DBNAME );
	}

	public Class getObjQualifyingClass() {
		return( ICFBamSchemaDefObj.class );
	}


	public void minimizeMemory() {
		allChain = null;
		indexByTenantIdx = null;
		indexByChainTableIdx = null;
		indexByDefSchemaIdx = null;
		indexByUNameIdx = null;
		indexByPrevRelIdx = null;
		indexByNextRelIdx = null;
		List<ICFBamChainObj> toForget = new LinkedList<ICFBamChainObj>();
		ICFBamChainObj cur = null;
		Iterator<ICFBamChainObj> iter = members.values().iterator();
		while( iter.hasNext() ) {
			cur = iter.next();
			toForget.add( cur );
		}
		iter = toForget.iterator();
		while( iter.hasNext() ) {
			cur = iter.next();
			cur.forget();
		}
	}
	/**
	 *	If your implementation subclasses the objects,
	 *	you'll want to overload the constructByClassCode()
	 *	implementation to return your implementation's
	 *	instances instead of the base implementation.
	 *
	 *	This is the sole factory for instances derived from
	 *	CFBamChainObj.
	 */
	public ICFBamChainObj newInstance() {
		ICFBamChainObj inst = new CFBamChainObj( schema );
		return( inst );
	}

	/**
	 *	If your implementation subclasses the objects,
	 *	you'll want to overload the constructByClassCode()
	 *	implementation to return your implementation's
	 *	instances instead of the base implementation.
	 *
	 *	This is the sole factory for instances derived from
	 *	CFBamChainObj.
	 */
	public ICFBamChainEditObj newEditInstance( ICFBamChainObj orig ) {
		ICFBamChainEditObj edit = new CFBamChainEditObj( orig );
		return( edit );
	}

	public ICFBamChainObj realiseChain( ICFBamChainObj Obj ) {
		ICFBamChainObj obj = Obj;
		CFBamChainPKey pkey = obj.getPKey();
		ICFBamChainObj keepObj = null;
		if( members.containsKey( pkey ) && ( null != members.get( pkey ) ) ) {
			ICFBamChainObj existingObj = members.get( pkey );
			keepObj = existingObj;

			/*
			 *	We always rebind the data because if we're being called, some index has
			 *	been updated and is refreshing it's data, which may or may not have changed
			 */

			// Detach object from alternate and duplicate indexes, leave PKey alone

			if( indexByTenantIdx != null ) {
				CFBamChainByTenantIdxKey keyTenantIdx =
					((ICFBamSchema)schema.getBackingStore()).getFactoryChain().newTenantIdxKey();
				keyTenantIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				Map<CFBamChainPKey, ICFBamChainObj > mapTenantIdx = indexByTenantIdx.get( keyTenantIdx );
				if( mapTenantIdx != null ) {
					mapTenantIdx.remove( keepObj.getPKey() );
					if( mapTenantIdx.size() <= 0 ) {
						indexByTenantIdx.remove( keyTenantIdx );
					}
				}
			}

			if( indexByChainTableIdx != null ) {
				CFBamChainByChainTableIdxKey keyChainTableIdx =
					((ICFBamSchema)schema.getBackingStore()).getFactoryChain().newChainTableIdxKey();
				keyChainTableIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				keyChainTableIdx.setRequiredTableId( keepObj.getRequiredTableId() );
				Map<CFBamChainPKey, ICFBamChainObj > mapChainTableIdx = indexByChainTableIdx.get( keyChainTableIdx );
				if( mapChainTableIdx != null ) {
					mapChainTableIdx.remove( keepObj.getPKey() );
					if( mapChainTableIdx.size() <= 0 ) {
						indexByChainTableIdx.remove( keyChainTableIdx );
					}
				}
			}

			if( indexByDefSchemaIdx != null ) {
				CFBamChainByDefSchemaIdxKey keyDefSchemaIdx =
					((ICFBamSchema)schema.getBackingStore()).getFactoryChain().newDefSchemaIdxKey();
				keyDefSchemaIdx.setOptionalDefSchemaTenantId( keepObj.getOptionalDefSchemaTenantId() );
				keyDefSchemaIdx.setOptionalDefSchemaId( keepObj.getOptionalDefSchemaId() );
				Map<CFBamChainPKey, ICFBamChainObj > mapDefSchemaIdx = indexByDefSchemaIdx.get( keyDefSchemaIdx );
				if( mapDefSchemaIdx != null ) {
					mapDefSchemaIdx.remove( keepObj.getPKey() );
					if( mapDefSchemaIdx.size() <= 0 ) {
						indexByDefSchemaIdx.remove( keyDefSchemaIdx );
					}
				}
			}

			if( indexByUNameIdx != null ) {
				CFBamChainByUNameIdxKey keyUNameIdx =
					((ICFBamSchema)schema.getBackingStore()).getFactoryChain().newUNameIdxKey();
				keyUNameIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				keyUNameIdx.setRequiredTableId( keepObj.getRequiredTableId() );
				keyUNameIdx.setRequiredName( keepObj.getRequiredName() );
				indexByUNameIdx.remove( keyUNameIdx );
			}

			if( indexByPrevRelIdx != null ) {
				CFBamChainByPrevRelIdxKey keyPrevRelIdx =
					((ICFBamSchema)schema.getBackingStore()).getFactoryChain().newPrevRelIdxKey();
				keyPrevRelIdx.setRequiredPrevRelationTenantId( keepObj.getRequiredPrevRelationTenantId() );
				keyPrevRelIdx.setRequiredPrevRelationId( keepObj.getRequiredPrevRelationId() );
				Map<CFBamChainPKey, ICFBamChainObj > mapPrevRelIdx = indexByPrevRelIdx.get( keyPrevRelIdx );
				if( mapPrevRelIdx != null ) {
					mapPrevRelIdx.remove( keepObj.getPKey() );
					if( mapPrevRelIdx.size() <= 0 ) {
						indexByPrevRelIdx.remove( keyPrevRelIdx );
					}
				}
			}

			if( indexByNextRelIdx != null ) {
				CFBamChainByNextRelIdxKey keyNextRelIdx =
					((ICFBamSchema)schema.getBackingStore()).getFactoryChain().newNextRelIdxKey();
				keyNextRelIdx.setRequiredNextRelationTenantId( keepObj.getRequiredNextRelationTenantId() );
				keyNextRelIdx.setRequiredNextRelationId( keepObj.getRequiredNextRelationId() );
				Map<CFBamChainPKey, ICFBamChainObj > mapNextRelIdx = indexByNextRelIdx.get( keyNextRelIdx );
				if( mapNextRelIdx != null ) {
					mapNextRelIdx.remove( keepObj.getPKey() );
					if( mapNextRelIdx.size() <= 0 ) {
						indexByNextRelIdx.remove( keyNextRelIdx );
					}
				}
			}

			keepObj.setBuff( Obj.getBuff() );
			// Attach new object to alternate and duplicate indexes -- PKey stay stable

			if( indexByTenantIdx != null ) {
				CFBamChainByTenantIdxKey keyTenantIdx =
					((ICFBamSchema)schema.getBackingStore()).getFactoryChain().newTenantIdxKey();
				keyTenantIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				Map<CFBamChainPKey, ICFBamChainObj > mapTenantIdx = indexByTenantIdx.get( keyTenantIdx );
				if( mapTenantIdx != null ) {
					mapTenantIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByChainTableIdx != null ) {
				CFBamChainByChainTableIdxKey keyChainTableIdx =
					((ICFBamSchema)schema.getBackingStore()).getFactoryChain().newChainTableIdxKey();
				keyChainTableIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				keyChainTableIdx.setRequiredTableId( keepObj.getRequiredTableId() );
				Map<CFBamChainPKey, ICFBamChainObj > mapChainTableIdx = indexByChainTableIdx.get( keyChainTableIdx );
				if( mapChainTableIdx != null ) {
					mapChainTableIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByDefSchemaIdx != null ) {
				CFBamChainByDefSchemaIdxKey keyDefSchemaIdx =
					((ICFBamSchema)schema.getBackingStore()).getFactoryChain().newDefSchemaIdxKey();
				keyDefSchemaIdx.setOptionalDefSchemaTenantId( keepObj.getOptionalDefSchemaTenantId() );
				keyDefSchemaIdx.setOptionalDefSchemaId( keepObj.getOptionalDefSchemaId() );
				Map<CFBamChainPKey, ICFBamChainObj > mapDefSchemaIdx = indexByDefSchemaIdx.get( keyDefSchemaIdx );
				if( mapDefSchemaIdx != null ) {
					mapDefSchemaIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByUNameIdx != null ) {
				CFBamChainByUNameIdxKey keyUNameIdx =
					((ICFBamSchema)schema.getBackingStore()).getFactoryChain().newUNameIdxKey();
				keyUNameIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				keyUNameIdx.setRequiredTableId( keepObj.getRequiredTableId() );
				keyUNameIdx.setRequiredName( keepObj.getRequiredName() );
				indexByUNameIdx.put( keyUNameIdx, keepObj );
			}

			if( indexByPrevRelIdx != null ) {
				CFBamChainByPrevRelIdxKey keyPrevRelIdx =
					((ICFBamSchema)schema.getBackingStore()).getFactoryChain().newPrevRelIdxKey();
				keyPrevRelIdx.setRequiredPrevRelationTenantId( keepObj.getRequiredPrevRelationTenantId() );
				keyPrevRelIdx.setRequiredPrevRelationId( keepObj.getRequiredPrevRelationId() );
				Map<CFBamChainPKey, ICFBamChainObj > mapPrevRelIdx = indexByPrevRelIdx.get( keyPrevRelIdx );
				if( mapPrevRelIdx != null ) {
					mapPrevRelIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByNextRelIdx != null ) {
				CFBamChainByNextRelIdxKey keyNextRelIdx =
					((ICFBamSchema)schema.getBackingStore()).getFactoryChain().newNextRelIdxKey();
				keyNextRelIdx.setRequiredNextRelationTenantId( keepObj.getRequiredNextRelationTenantId() );
				keyNextRelIdx.setRequiredNextRelationId( keepObj.getRequiredNextRelationId() );
				Map<CFBamChainPKey, ICFBamChainObj > mapNextRelIdx = indexByNextRelIdx.get( keyNextRelIdx );
				if( mapNextRelIdx != null ) {
					mapNextRelIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( allChain != null ) {
				allChain.put( keepObj.getPKey(), keepObj );
			}
		}
		else {
			keepObj = obj;
			keepObj.setIsNew( false );

			// Attach new object to PKey, all, alternate, and duplicate indexes
			members.put( keepObj.getPKey(), keepObj );
			if( allChain != null ) {
				allChain.put( keepObj.getPKey(), keepObj );
			}

			if( indexByTenantIdx != null ) {
				CFBamChainByTenantIdxKey keyTenantIdx =
					((ICFBamSchema)schema.getBackingStore()).getFactoryChain().newTenantIdxKey();
				keyTenantIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				Map<CFBamChainPKey, ICFBamChainObj > mapTenantIdx = indexByTenantIdx.get( keyTenantIdx );
				if( mapTenantIdx != null ) {
					mapTenantIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByChainTableIdx != null ) {
				CFBamChainByChainTableIdxKey keyChainTableIdx =
					((ICFBamSchema)schema.getBackingStore()).getFactoryChain().newChainTableIdxKey();
				keyChainTableIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				keyChainTableIdx.setRequiredTableId( keepObj.getRequiredTableId() );
				Map<CFBamChainPKey, ICFBamChainObj > mapChainTableIdx = indexByChainTableIdx.get( keyChainTableIdx );
				if( mapChainTableIdx != null ) {
					mapChainTableIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByDefSchemaIdx != null ) {
				CFBamChainByDefSchemaIdxKey keyDefSchemaIdx =
					((ICFBamSchema)schema.getBackingStore()).getFactoryChain().newDefSchemaIdxKey();
				keyDefSchemaIdx.setOptionalDefSchemaTenantId( keepObj.getOptionalDefSchemaTenantId() );
				keyDefSchemaIdx.setOptionalDefSchemaId( keepObj.getOptionalDefSchemaId() );
				Map<CFBamChainPKey, ICFBamChainObj > mapDefSchemaIdx = indexByDefSchemaIdx.get( keyDefSchemaIdx );
				if( mapDefSchemaIdx != null ) {
					mapDefSchemaIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByUNameIdx != null ) {
				CFBamChainByUNameIdxKey keyUNameIdx =
					((ICFBamSchema)schema.getBackingStore()).getFactoryChain().newUNameIdxKey();
				keyUNameIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				keyUNameIdx.setRequiredTableId( keepObj.getRequiredTableId() );
				keyUNameIdx.setRequiredName( keepObj.getRequiredName() );
				indexByUNameIdx.put( keyUNameIdx, keepObj );
			}

			if( indexByPrevRelIdx != null ) {
				CFBamChainByPrevRelIdxKey keyPrevRelIdx =
					((ICFBamSchema)schema.getBackingStore()).getFactoryChain().newPrevRelIdxKey();
				keyPrevRelIdx.setRequiredPrevRelationTenantId( keepObj.getRequiredPrevRelationTenantId() );
				keyPrevRelIdx.setRequiredPrevRelationId( keepObj.getRequiredPrevRelationId() );
				Map<CFBamChainPKey, ICFBamChainObj > mapPrevRelIdx = indexByPrevRelIdx.get( keyPrevRelIdx );
				if( mapPrevRelIdx != null ) {
					mapPrevRelIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByNextRelIdx != null ) {
				CFBamChainByNextRelIdxKey keyNextRelIdx =
					((ICFBamSchema)schema.getBackingStore()).getFactoryChain().newNextRelIdxKey();
				keyNextRelIdx.setRequiredNextRelationTenantId( keepObj.getRequiredNextRelationTenantId() );
				keyNextRelIdx.setRequiredNextRelationId( keepObj.getRequiredNextRelationId() );
				Map<CFBamChainPKey, ICFBamChainObj > mapNextRelIdx = indexByNextRelIdx.get( keyNextRelIdx );
				if( mapNextRelIdx != null ) {
					mapNextRelIdx.put( keepObj.getPKey(), keepObj );
				}
			}

		}
		return( keepObj );
	}

	public ICFBamChainObj createChain( ICFBamChainObj Obj ) {
		ICFBamChainObj obj = Obj;
		CFBamChainBuff buff = obj.getChainBuff();
		((ICFBamSchema)schema.getBackingStore()).getTableChain().createChain(
			schema.getAuthorization(),
			buff );
		obj.copyBuffToPKey();
		obj = obj.realise();
		obj.endEdit();
		return( obj );
	}

	public ICFBamChainObj readChain( CFBamChainPKey pkey ) {
		return( readChain( pkey, false ) );
	}

	public ICFBamChainObj readChain( CFBamChainPKey pkey, boolean forceRead ) {
		ICFBamChainObj obj = null;
		if( ( ! forceRead ) && members.containsKey( pkey ) ) {
			obj = members.get( pkey );
		}
		else {
			CFBamChainBuff readBuff = ((ICFBamSchema)schema.getBackingStore()).getTableChain().readDerivedByIdIdx( schema.getAuthorization(),
				pkey.getRequiredTenantId(),
				pkey.getRequiredId() );
			if( readBuff != null ) {
				obj = schema.getChainTableObj().newInstance();
				obj.setPKey( ((ICFBamSchema)schema.getBackingStore()).getFactoryChain().newPKey() );
				obj.setBuff( readBuff );
				obj = (ICFBamChainObj)obj.realise();
			}
		}
		return( obj );
	}

	public ICFBamChainObj readCachedChain( CFBamChainPKey pkey ) {
		ICFBamChainObj obj = null;
		if( members.containsKey( pkey ) ) {
			obj = members.get( pkey );
		}
		return( obj );
	}

	public void reallyDeepDisposeChain( ICFBamChainObj obj )
	{
		final String S_ProcName = "CFBamChainTableObj.reallyDeepDisposeChain() ";
		String classCode;
		if( obj == null ) {
			return;
		}
		CFBamChainPKey pkey = obj.getPKey();
		ICFBamChainObj existing = readCachedChain( pkey );
		if( existing == null ) {
			return;
		}
		members.remove( pkey );
		CFBamChainByTenantIdxKey keyTenantIdx = ((ICFBamSchema)schema.getBackingStore()).getFactoryChain().newTenantIdxKey();
		keyTenantIdx.setRequiredTenantId( existing.getRequiredTenantId() );

		CFBamChainByChainTableIdxKey keyChainTableIdx = ((ICFBamSchema)schema.getBackingStore()).getFactoryChain().newChainTableIdxKey();
		keyChainTableIdx.setRequiredTenantId( existing.getRequiredTenantId() );
		keyChainTableIdx.setRequiredTableId( existing.getRequiredTableId() );

		CFBamChainByDefSchemaIdxKey keyDefSchemaIdx = ((ICFBamSchema)schema.getBackingStore()).getFactoryChain().newDefSchemaIdxKey();
		keyDefSchemaIdx.setOptionalDefSchemaTenantId( existing.getOptionalDefSchemaTenantId() );
		keyDefSchemaIdx.setOptionalDefSchemaId( existing.getOptionalDefSchemaId() );

		CFBamChainByUNameIdxKey keyUNameIdx = ((ICFBamSchema)schema.getBackingStore()).getFactoryChain().newUNameIdxKey();
		keyUNameIdx.setRequiredTenantId( existing.getRequiredTenantId() );
		keyUNameIdx.setRequiredTableId( existing.getRequiredTableId() );
		keyUNameIdx.setRequiredName( existing.getRequiredName() );

		CFBamChainByPrevRelIdxKey keyPrevRelIdx = ((ICFBamSchema)schema.getBackingStore()).getFactoryChain().newPrevRelIdxKey();
		keyPrevRelIdx.setRequiredPrevRelationTenantId( existing.getRequiredPrevRelationTenantId() );
		keyPrevRelIdx.setRequiredPrevRelationId( existing.getRequiredPrevRelationId() );

		CFBamChainByNextRelIdxKey keyNextRelIdx = ((ICFBamSchema)schema.getBackingStore()).getFactoryChain().newNextRelIdxKey();
		keyNextRelIdx.setRequiredNextRelationTenantId( existing.getRequiredNextRelationTenantId() );
		keyNextRelIdx.setRequiredNextRelationId( existing.getRequiredNextRelationId() );



		if( indexByTenantIdx != null ) {
			if( indexByTenantIdx.containsKey( keyTenantIdx ) ) {
				indexByTenantIdx.get( keyTenantIdx ).remove( pkey );
				if( indexByTenantIdx.get( keyTenantIdx ).size() <= 0 ) {
					indexByTenantIdx.remove( keyTenantIdx );
				}
			}
		}

		if( indexByChainTableIdx != null ) {
			if( indexByChainTableIdx.containsKey( keyChainTableIdx ) ) {
				indexByChainTableIdx.get( keyChainTableIdx ).remove( pkey );
				if( indexByChainTableIdx.get( keyChainTableIdx ).size() <= 0 ) {
					indexByChainTableIdx.remove( keyChainTableIdx );
				}
			}
		}

		if( indexByDefSchemaIdx != null ) {
			if( indexByDefSchemaIdx.containsKey( keyDefSchemaIdx ) ) {
				indexByDefSchemaIdx.get( keyDefSchemaIdx ).remove( pkey );
				if( indexByDefSchemaIdx.get( keyDefSchemaIdx ).size() <= 0 ) {
					indexByDefSchemaIdx.remove( keyDefSchemaIdx );
				}
			}
		}

		if( indexByUNameIdx != null ) {
			indexByUNameIdx.remove( keyUNameIdx );
		}

		if( indexByPrevRelIdx != null ) {
			if( indexByPrevRelIdx.containsKey( keyPrevRelIdx ) ) {
				indexByPrevRelIdx.get( keyPrevRelIdx ).remove( pkey );
				if( indexByPrevRelIdx.get( keyPrevRelIdx ).size() <= 0 ) {
					indexByPrevRelIdx.remove( keyPrevRelIdx );
				}
			}
		}

		if( indexByNextRelIdx != null ) {
			if( indexByNextRelIdx.containsKey( keyNextRelIdx ) ) {
				indexByNextRelIdx.get( keyNextRelIdx ).remove( pkey );
				if( indexByNextRelIdx.get( keyNextRelIdx ).size() <= 0 ) {
					indexByNextRelIdx.remove( keyNextRelIdx );
				}
			}
		}


	}
	public void deepDisposeChain( CFBamChainPKey pkey ) {
		ICFBamChainObj obj = readCachedChain( pkey );
		if( obj != null ) {
			obj.forget();
		}
	}

	public ICFBamChainObj lockChain( CFBamChainPKey pkey ) {
		ICFBamChainObj locked = null;
		CFBamChainBuff lockBuff = ((ICFBamSchema)schema.getBackingStore()).getTableChain().lockDerived( schema.getAuthorization(), pkey );
		if( lockBuff != null ) {
				locked = schema.getChainTableObj().newInstance();
			locked.setPKey( ((ICFBamSchema)schema.getBackingStore()).getFactoryChain().newPKey() );
			locked.setBuff( lockBuff );
			locked = (ICFBamChainObj)locked.realise();
		}
		else {
			throw new CFLibCollisionDetectedException( getClass(), "lockChain", pkey );
		}
		return( locked );
	}

	public List<ICFBamChainObj> readAllChain() {
		return( readAllChain( false ) );
	}

	public List<ICFBamChainObj> readAllChain( boolean forceRead ) {
		final String S_ProcName = "readAllChain";
		if( ( allChain == null ) || forceRead ) {
			Map<CFBamChainPKey, ICFBamChainObj> map = new HashMap<CFBamChainPKey,ICFBamChainObj>();
			allChain = map;
			CFBamChainBuff[] buffList = ((ICFBamSchema)schema.getBackingStore()).getTableChain().readAllDerived( schema.getAuthorization() );
			CFBamChainBuff buff;
			ICFBamChainObj obj;
			for( int idx = 0; idx < buffList.length; idx ++ ) {
				buff = buffList[ idx ];
				obj = newInstance();
				obj.setPKey( ((ICFBamSchema)schema.getBackingStore()).getFactoryChain().newPKey() );
				obj.setBuff( buff );
				ICFBamChainObj realised = (ICFBamChainObj)obj.realise();
			}
		}
		int len = allChain.size();
		ICFBamChainObj arr[] = new ICFBamChainObj[len];
		Iterator<ICFBamChainObj> valIter = allChain.values().iterator();
		int idx = 0;
		while( ( idx < len ) && valIter.hasNext() ) {
			arr[idx++] = valIter.next();
		}
		if( idx < len ) {
			throw new CFLibArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"idx",
				idx,
				len );
		}
		else if( valIter.hasNext() ) {
			throw new CFLibArgumentOverflowException( getClass(),
					S_ProcName,
					0,
					"idx",
					idx,
					len );
		}
		ArrayList<ICFBamChainObj> arrayList = new ArrayList<ICFBamChainObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<ICFBamChainObj> cmp = new Comparator<ICFBamChainObj>() {
			public int compare( ICFBamChainObj lhs, ICFBamChainObj rhs ) {
				if( lhs == null ) {
					if( rhs == null ) {
						return( 0 );
					}
					else {
						return( -1 );
					}
				}
				else if( rhs == null ) {
					return( 1 );
				}
				else {
					CFBamChainPKey lhsPKey = lhs.getPKey();
					CFBamChainPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<ICFBamChainObj> sortedList = arrayList;
		return( sortedList );
	}

	public List<ICFBamChainObj> readCachedAllChain() {
		final String S_ProcName = "readCachedAllChain";
		ArrayList<ICFBamChainObj> arrayList = new ArrayList<ICFBamChainObj>();
		if( allChain != null ) {
			int len = allChain.size();
			ICFBamChainObj arr[] = new ICFBamChainObj[len];
			Iterator<ICFBamChainObj> valIter = allChain.values().iterator();
			int idx = 0;
			while( ( idx < len ) && valIter.hasNext() ) {
				arr[idx++] = valIter.next();
			}
			if( idx < len ) {
				throw new CFLibArgumentUnderflowException( getClass(),
					S_ProcName,
					0,
					"idx",
					idx,
					len );
			}
			else if( valIter.hasNext() ) {
				throw new CFLibArgumentOverflowException( getClass(),
						S_ProcName,
						0,
						"idx",
						idx,
						len );
			}
			for( idx = 0; idx < len; idx ++ ) {
				arrayList.add( arr[idx] );
			}
		}
		Comparator<ICFBamChainObj> cmp = new Comparator<ICFBamChainObj>() {
			public int compare( ICFBamChainObj lhs, ICFBamChainObj rhs ) {
				if( lhs == null ) {
					if( rhs == null ) {
						return( 0 );
					}
					else {
						return( -1 );
					}
				}
				else if( rhs == null ) {
					return( 1 );
				}
				else {
					CFBamChainPKey lhsPKey = lhs.getPKey();
					CFBamChainPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	public ICFBamChainObj readChainByIdIdx( long TenantId,
		long Id )
	{
		return( readChainByIdIdx( TenantId,
			Id,
			false ) );
	}

	public ICFBamChainObj readChainByIdIdx( long TenantId,
		long Id, boolean forceRead )
	{
		CFBamChainPKey pkey = ((ICFBamSchema)schema.getBackingStore()).getFactoryChain().newPKey();
		pkey.setRequiredTenantId( TenantId );
		pkey.setRequiredId( Id );
		ICFBamChainObj obj = readChain( pkey, forceRead );
		return( obj );
	}

	public List<ICFBamChainObj> readChainByTenantIdx( long TenantId )
	{
		return( readChainByTenantIdx( TenantId,
			false ) );
	}

	public List<ICFBamChainObj> readChainByTenantIdx( long TenantId,
		boolean forceRead )
	{
		final String S_ProcName = "readChainByTenantIdx";
		CFBamChainByTenantIdxKey key = ((ICFBamSchema)schema.getBackingStore()).getFactoryChain().newTenantIdxKey();
		key.setRequiredTenantId( TenantId );
		Map<CFBamChainPKey, ICFBamChainObj> dict;
		if( indexByTenantIdx == null ) {
			indexByTenantIdx = new HashMap< CFBamChainByTenantIdxKey,
				Map< CFBamChainPKey, ICFBamChainObj > >();
		}
		if( ( ! forceRead ) && indexByTenantIdx.containsKey( key ) ) {
			dict = indexByTenantIdx.get( key );
		}
		else {
			dict = new HashMap<CFBamChainPKey, ICFBamChainObj>();
			ICFBamChainObj obj;
			CFBamChainBuff[] buffList = ((ICFBamSchema)schema.getBackingStore()).getTableChain().readDerivedByTenantIdx( schema.getAuthorization(),
				TenantId );
			CFBamChainBuff buff;
			for( int idx = 0; idx < buffList.length; idx ++ ) {
				buff = buffList[ idx ];
				obj = schema.getChainTableObj().newInstance();
				obj.setPKey( ((ICFBamSchema)schema.getBackingStore()).getFactoryChain().newPKey() );
				obj.setBuff( buff );
				ICFBamChainObj realised = (ICFBamChainObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByTenantIdx.put( key, dict );
		}
		int len = dict.size();
		ICFBamChainObj arr[] = new ICFBamChainObj[len];
		Iterator<ICFBamChainObj> valIter = dict.values().iterator();
		int idx = 0;
		while( ( idx < len ) && valIter.hasNext() ) {
			arr[idx++] = valIter.next();
		}
		if( idx < len ) {
			throw new CFLibArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"idx",
				idx,
				len );
		}
		else if( valIter.hasNext() ) {
			throw new CFLibArgumentOverflowException( getClass(),
					S_ProcName,
					0,
					"idx",
					idx,
					len );
		}
		ArrayList<ICFBamChainObj> arrayList = new ArrayList<ICFBamChainObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<ICFBamChainObj> cmp = new Comparator<ICFBamChainObj>() {
			public int compare( ICFBamChainObj lhs, ICFBamChainObj rhs ) {
				if( lhs == null ) {
					if( rhs == null ) {
						return( 0 );
					}
					else {
						return( -1 );
					}
				}
				else if( rhs == null ) {
					return( 1 );
				}
				else {
					CFBamChainPKey lhsPKey = lhs.getPKey();
					CFBamChainPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<ICFBamChainObj> sortedList = arrayList;
		return( sortedList );
	}

	public List<ICFBamChainObj> readChainByChainTableIdx( long TenantId,
		long TableId )
	{
		return( readChainByChainTableIdx( TenantId,
			TableId,
			false ) );
	}

	public List<ICFBamChainObj> readChainByChainTableIdx( long TenantId,
		long TableId,
		boolean forceRead )
	{
		final String S_ProcName = "readChainByChainTableIdx";
		CFBamChainByChainTableIdxKey key = ((ICFBamSchema)schema.getBackingStore()).getFactoryChain().newChainTableIdxKey();
		key.setRequiredTenantId( TenantId );
		key.setRequiredTableId( TableId );
		Map<CFBamChainPKey, ICFBamChainObj> dict;
		if( indexByChainTableIdx == null ) {
			indexByChainTableIdx = new HashMap< CFBamChainByChainTableIdxKey,
				Map< CFBamChainPKey, ICFBamChainObj > >();
		}
		if( ( ! forceRead ) && indexByChainTableIdx.containsKey( key ) ) {
			dict = indexByChainTableIdx.get( key );
		}
		else {
			dict = new HashMap<CFBamChainPKey, ICFBamChainObj>();
			ICFBamChainObj obj;
			CFBamChainBuff[] buffList = ((ICFBamSchema)schema.getBackingStore()).getTableChain().readDerivedByChainTableIdx( schema.getAuthorization(),
				TenantId,
				TableId );
			CFBamChainBuff buff;
			for( int idx = 0; idx < buffList.length; idx ++ ) {
				buff = buffList[ idx ];
				obj = schema.getChainTableObj().newInstance();
				obj.setPKey( ((ICFBamSchema)schema.getBackingStore()).getFactoryChain().newPKey() );
				obj.setBuff( buff );
				ICFBamChainObj realised = (ICFBamChainObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByChainTableIdx.put( key, dict );
		}
		int len = dict.size();
		ICFBamChainObj arr[] = new ICFBamChainObj[len];
		Iterator<ICFBamChainObj> valIter = dict.values().iterator();
		int idx = 0;
		while( ( idx < len ) && valIter.hasNext() ) {
			arr[idx++] = valIter.next();
		}
		if( idx < len ) {
			throw new CFLibArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"idx",
				idx,
				len );
		}
		else if( valIter.hasNext() ) {
			throw new CFLibArgumentOverflowException( getClass(),
					S_ProcName,
					0,
					"idx",
					idx,
					len );
		}
		ArrayList<ICFBamChainObj> arrayList = new ArrayList<ICFBamChainObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<ICFBamChainObj> cmp = new Comparator<ICFBamChainObj>() {
			public int compare( ICFBamChainObj lhs, ICFBamChainObj rhs ) {
				if( lhs == null ) {
					if( rhs == null ) {
						return( 0 );
					}
					else {
						return( -1 );
					}
				}
				else if( rhs == null ) {
					return( 1 );
				}
				else {
					CFBamChainPKey lhsPKey = lhs.getPKey();
					CFBamChainPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<ICFBamChainObj> sortedList = arrayList;
		return( sortedList );
	}

	public List<ICFBamChainObj> readChainByDefSchemaIdx( Long DefSchemaTenantId,
		Long DefSchemaId )
	{
		return( readChainByDefSchemaIdx( DefSchemaTenantId,
			DefSchemaId,
			false ) );
	}

	public List<ICFBamChainObj> readChainByDefSchemaIdx( Long DefSchemaTenantId,
		Long DefSchemaId,
		boolean forceRead )
	{
		final String S_ProcName = "readChainByDefSchemaIdx";
		CFBamChainByDefSchemaIdxKey key = ((ICFBamSchema)schema.getBackingStore()).getFactoryChain().newDefSchemaIdxKey();
		key.setOptionalDefSchemaTenantId( DefSchemaTenantId );
		key.setOptionalDefSchemaId( DefSchemaId );
		Map<CFBamChainPKey, ICFBamChainObj> dict;
		if( indexByDefSchemaIdx == null ) {
			indexByDefSchemaIdx = new HashMap< CFBamChainByDefSchemaIdxKey,
				Map< CFBamChainPKey, ICFBamChainObj > >();
		}
		if( ( ! forceRead ) && indexByDefSchemaIdx.containsKey( key ) ) {
			dict = indexByDefSchemaIdx.get( key );
		}
		else {
			dict = new HashMap<CFBamChainPKey, ICFBamChainObj>();
			ICFBamChainObj obj;
			CFBamChainBuff[] buffList = ((ICFBamSchema)schema.getBackingStore()).getTableChain().readDerivedByDefSchemaIdx( schema.getAuthorization(),
				DefSchemaTenantId,
				DefSchemaId );
			CFBamChainBuff buff;
			for( int idx = 0; idx < buffList.length; idx ++ ) {
				buff = buffList[ idx ];
				obj = schema.getChainTableObj().newInstance();
				obj.setPKey( ((ICFBamSchema)schema.getBackingStore()).getFactoryChain().newPKey() );
				obj.setBuff( buff );
				ICFBamChainObj realised = (ICFBamChainObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByDefSchemaIdx.put( key, dict );
		}
		int len = dict.size();
		ICFBamChainObj arr[] = new ICFBamChainObj[len];
		Iterator<ICFBamChainObj> valIter = dict.values().iterator();
		int idx = 0;
		while( ( idx < len ) && valIter.hasNext() ) {
			arr[idx++] = valIter.next();
		}
		if( idx < len ) {
			throw new CFLibArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"idx",
				idx,
				len );
		}
		else if( valIter.hasNext() ) {
			throw new CFLibArgumentOverflowException( getClass(),
					S_ProcName,
					0,
					"idx",
					idx,
					len );
		}
		ArrayList<ICFBamChainObj> arrayList = new ArrayList<ICFBamChainObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<ICFBamChainObj> cmp = new Comparator<ICFBamChainObj>() {
			public int compare( ICFBamChainObj lhs, ICFBamChainObj rhs ) {
				if( lhs == null ) {
					if( rhs == null ) {
						return( 0 );
					}
					else {
						return( -1 );
					}
				}
				else if( rhs == null ) {
					return( 1 );
				}
				else {
					CFBamChainPKey lhsPKey = lhs.getPKey();
					CFBamChainPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<ICFBamChainObj> sortedList = arrayList;
		return( sortedList );
	}

	public ICFBamChainObj readChainByUNameIdx( long TenantId,
		long TableId,
		String Name )
	{
		return( readChainByUNameIdx( TenantId,
			TableId,
			Name,
			false ) );
	}

	public ICFBamChainObj readChainByUNameIdx( long TenantId,
		long TableId,
		String Name, boolean forceRead )
	{
		if( indexByUNameIdx == null ) {
			indexByUNameIdx = new HashMap< CFBamChainByUNameIdxKey,
				ICFBamChainObj >();
		}
		CFBamChainByUNameIdxKey key = ((ICFBamSchema)schema.getBackingStore()).getFactoryChain().newUNameIdxKey();
		key.setRequiredTenantId( TenantId );
		key.setRequiredTableId( TableId );
		key.setRequiredName( Name );
		ICFBamChainObj obj = null;
		if( ( ! forceRead ) && indexByUNameIdx.containsKey( key ) ) {
			obj = indexByUNameIdx.get( key );
		}
		else {
			CFBamChainBuff buff = ((ICFBamSchema)schema.getBackingStore()).getTableChain().readDerivedByUNameIdx( schema.getAuthorization(),
				TenantId,
				TableId,
				Name );
			if( buff != null ) {
				obj = schema.getChainTableObj().newInstance();
				obj.setPKey( ((ICFBamSchema)schema.getBackingStore()).getFactoryChain().newPKey() );
				obj.setBuff( buff );
				obj = (ICFBamChainObj)obj.realise();
			}
		}
		return( obj );
	}

	public List<ICFBamChainObj> readChainByPrevRelIdx( long PrevRelationTenantId,
		long PrevRelationId )
	{
		return( readChainByPrevRelIdx( PrevRelationTenantId,
			PrevRelationId,
			false ) );
	}

	public List<ICFBamChainObj> readChainByPrevRelIdx( long PrevRelationTenantId,
		long PrevRelationId,
		boolean forceRead )
	{
		final String S_ProcName = "readChainByPrevRelIdx";
		CFBamChainByPrevRelIdxKey key = ((ICFBamSchema)schema.getBackingStore()).getFactoryChain().newPrevRelIdxKey();
		key.setRequiredPrevRelationTenantId( PrevRelationTenantId );
		key.setRequiredPrevRelationId( PrevRelationId );
		Map<CFBamChainPKey, ICFBamChainObj> dict;
		if( indexByPrevRelIdx == null ) {
			indexByPrevRelIdx = new HashMap< CFBamChainByPrevRelIdxKey,
				Map< CFBamChainPKey, ICFBamChainObj > >();
		}
		if( ( ! forceRead ) && indexByPrevRelIdx.containsKey( key ) ) {
			dict = indexByPrevRelIdx.get( key );
		}
		else {
			dict = new HashMap<CFBamChainPKey, ICFBamChainObj>();
			ICFBamChainObj obj;
			CFBamChainBuff[] buffList = ((ICFBamSchema)schema.getBackingStore()).getTableChain().readDerivedByPrevRelIdx( schema.getAuthorization(),
				PrevRelationTenantId,
				PrevRelationId );
			CFBamChainBuff buff;
			for( int idx = 0; idx < buffList.length; idx ++ ) {
				buff = buffList[ idx ];
				obj = schema.getChainTableObj().newInstance();
				obj.setPKey( ((ICFBamSchema)schema.getBackingStore()).getFactoryChain().newPKey() );
				obj.setBuff( buff );
				ICFBamChainObj realised = (ICFBamChainObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByPrevRelIdx.put( key, dict );
		}
		int len = dict.size();
		ICFBamChainObj arr[] = new ICFBamChainObj[len];
		Iterator<ICFBamChainObj> valIter = dict.values().iterator();
		int idx = 0;
		while( ( idx < len ) && valIter.hasNext() ) {
			arr[idx++] = valIter.next();
		}
		if( idx < len ) {
			throw new CFLibArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"idx",
				idx,
				len );
		}
		else if( valIter.hasNext() ) {
			throw new CFLibArgumentOverflowException( getClass(),
					S_ProcName,
					0,
					"idx",
					idx,
					len );
		}
		ArrayList<ICFBamChainObj> arrayList = new ArrayList<ICFBamChainObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<ICFBamChainObj> cmp = new Comparator<ICFBamChainObj>() {
			public int compare( ICFBamChainObj lhs, ICFBamChainObj rhs ) {
				if( lhs == null ) {
					if( rhs == null ) {
						return( 0 );
					}
					else {
						return( -1 );
					}
				}
				else if( rhs == null ) {
					return( 1 );
				}
				else {
					CFBamChainPKey lhsPKey = lhs.getPKey();
					CFBamChainPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<ICFBamChainObj> sortedList = arrayList;
		return( sortedList );
	}

	public List<ICFBamChainObj> readChainByNextRelIdx( long NextRelationTenantId,
		long NextRelationId )
	{
		return( readChainByNextRelIdx( NextRelationTenantId,
			NextRelationId,
			false ) );
	}

	public List<ICFBamChainObj> readChainByNextRelIdx( long NextRelationTenantId,
		long NextRelationId,
		boolean forceRead )
	{
		final String S_ProcName = "readChainByNextRelIdx";
		CFBamChainByNextRelIdxKey key = ((ICFBamSchema)schema.getBackingStore()).getFactoryChain().newNextRelIdxKey();
		key.setRequiredNextRelationTenantId( NextRelationTenantId );
		key.setRequiredNextRelationId( NextRelationId );
		Map<CFBamChainPKey, ICFBamChainObj> dict;
		if( indexByNextRelIdx == null ) {
			indexByNextRelIdx = new HashMap< CFBamChainByNextRelIdxKey,
				Map< CFBamChainPKey, ICFBamChainObj > >();
		}
		if( ( ! forceRead ) && indexByNextRelIdx.containsKey( key ) ) {
			dict = indexByNextRelIdx.get( key );
		}
		else {
			dict = new HashMap<CFBamChainPKey, ICFBamChainObj>();
			ICFBamChainObj obj;
			CFBamChainBuff[] buffList = ((ICFBamSchema)schema.getBackingStore()).getTableChain().readDerivedByNextRelIdx( schema.getAuthorization(),
				NextRelationTenantId,
				NextRelationId );
			CFBamChainBuff buff;
			for( int idx = 0; idx < buffList.length; idx ++ ) {
				buff = buffList[ idx ];
				obj = schema.getChainTableObj().newInstance();
				obj.setPKey( ((ICFBamSchema)schema.getBackingStore()).getFactoryChain().newPKey() );
				obj.setBuff( buff );
				ICFBamChainObj realised = (ICFBamChainObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByNextRelIdx.put( key, dict );
		}
		int len = dict.size();
		ICFBamChainObj arr[] = new ICFBamChainObj[len];
		Iterator<ICFBamChainObj> valIter = dict.values().iterator();
		int idx = 0;
		while( ( idx < len ) && valIter.hasNext() ) {
			arr[idx++] = valIter.next();
		}
		if( idx < len ) {
			throw new CFLibArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"idx",
				idx,
				len );
		}
		else if( valIter.hasNext() ) {
			throw new CFLibArgumentOverflowException( getClass(),
					S_ProcName,
					0,
					"idx",
					idx,
					len );
		}
		ArrayList<ICFBamChainObj> arrayList = new ArrayList<ICFBamChainObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<ICFBamChainObj> cmp = new Comparator<ICFBamChainObj>() {
			public int compare( ICFBamChainObj lhs, ICFBamChainObj rhs ) {
				if( lhs == null ) {
					if( rhs == null ) {
						return( 0 );
					}
					else {
						return( -1 );
					}
				}
				else if( rhs == null ) {
					return( 1 );
				}
				else {
					CFBamChainPKey lhsPKey = lhs.getPKey();
					CFBamChainPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<ICFBamChainObj> sortedList = arrayList;
		return( sortedList );
	}

	public ICFBamChainObj readCachedChainByIdIdx( long TenantId,
		long Id )
	{
		ICFBamChainObj obj = null;
		CFBamChainPKey pkey = ((ICFBamSchema)schema.getBackingStore()).getFactoryChain().newPKey();
		pkey.setRequiredTenantId( TenantId );
		pkey.setRequiredId( Id );
		obj = readCachedChain( pkey );
		return( obj );
	}

	public List<ICFBamChainObj> readCachedChainByTenantIdx( long TenantId )
	{
		final String S_ProcName = "readCachedChainByTenantIdx";
		CFBamChainByTenantIdxKey key = ((ICFBamSchema)schema.getBackingStore()).getFactoryChain().newTenantIdxKey();
		key.setRequiredTenantId( TenantId );
		ArrayList<ICFBamChainObj> arrayList = new ArrayList<ICFBamChainObj>();
		if( indexByTenantIdx != null ) {
			Map<CFBamChainPKey, ICFBamChainObj> dict;
			if( indexByTenantIdx.containsKey( key ) ) {
				dict = indexByTenantIdx.get( key );
				int len = dict.size();
				ICFBamChainObj arr[] = new ICFBamChainObj[len];
				Iterator<ICFBamChainObj> valIter = dict.values().iterator();
				int idx = 0;
				while( ( idx < len ) && valIter.hasNext() ) {
					arr[idx++] = valIter.next();
				}
				if( idx < len ) {
					throw new CFLibArgumentUnderflowException( getClass(),
						S_ProcName,
						0,
						"idx",
						idx,
						len );
				}
				else if( valIter.hasNext() ) {
					throw new CFLibArgumentOverflowException( getClass(),
							S_ProcName,
							0,
							"idx",
							idx,
							len );
				}
				for( idx = 0; idx < len; idx ++ ) {
					arrayList.add( arr[idx] );
				}
			}
		}
		else {
			ICFBamChainObj obj;
			Iterator<ICFBamChainObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getBuff().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<ICFBamChainObj> cmp = new Comparator<ICFBamChainObj>() {
			public int compare( ICFBamChainObj lhs, ICFBamChainObj rhs ) {
				if( lhs == null ) {
					if( rhs == null ) {
						return( 0 );
					}
					else {
						return( -1 );
					}
				}
				else if( rhs == null ) {
					return( 1 );
				}
				else {
					CFBamChainPKey lhsPKey = lhs.getPKey();
					CFBamChainPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	public List<ICFBamChainObj> readCachedChainByChainTableIdx( long TenantId,
		long TableId )
	{
		final String S_ProcName = "readCachedChainByChainTableIdx";
		CFBamChainByChainTableIdxKey key = ((ICFBamSchema)schema.getBackingStore()).getFactoryChain().newChainTableIdxKey();
		key.setRequiredTenantId( TenantId );
		key.setRequiredTableId( TableId );
		ArrayList<ICFBamChainObj> arrayList = new ArrayList<ICFBamChainObj>();
		if( indexByChainTableIdx != null ) {
			Map<CFBamChainPKey, ICFBamChainObj> dict;
			if( indexByChainTableIdx.containsKey( key ) ) {
				dict = indexByChainTableIdx.get( key );
				int len = dict.size();
				ICFBamChainObj arr[] = new ICFBamChainObj[len];
				Iterator<ICFBamChainObj> valIter = dict.values().iterator();
				int idx = 0;
				while( ( idx < len ) && valIter.hasNext() ) {
					arr[idx++] = valIter.next();
				}
				if( idx < len ) {
					throw new CFLibArgumentUnderflowException( getClass(),
						S_ProcName,
						0,
						"idx",
						idx,
						len );
				}
				else if( valIter.hasNext() ) {
					throw new CFLibArgumentOverflowException( getClass(),
							S_ProcName,
							0,
							"idx",
							idx,
							len );
				}
				for( idx = 0; idx < len; idx ++ ) {
					arrayList.add( arr[idx] );
				}
			}
		}
		else {
			ICFBamChainObj obj;
			Iterator<ICFBamChainObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getBuff().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<ICFBamChainObj> cmp = new Comparator<ICFBamChainObj>() {
			public int compare( ICFBamChainObj lhs, ICFBamChainObj rhs ) {
				if( lhs == null ) {
					if( rhs == null ) {
						return( 0 );
					}
					else {
						return( -1 );
					}
				}
				else if( rhs == null ) {
					return( 1 );
				}
				else {
					CFBamChainPKey lhsPKey = lhs.getPKey();
					CFBamChainPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	public List<ICFBamChainObj> readCachedChainByDefSchemaIdx( Long DefSchemaTenantId,
		Long DefSchemaId )
	{
		final String S_ProcName = "readCachedChainByDefSchemaIdx";
		CFBamChainByDefSchemaIdxKey key = ((ICFBamSchema)schema.getBackingStore()).getFactoryChain().newDefSchemaIdxKey();
		key.setOptionalDefSchemaTenantId( DefSchemaTenantId );
		key.setOptionalDefSchemaId( DefSchemaId );
		ArrayList<ICFBamChainObj> arrayList = new ArrayList<ICFBamChainObj>();
		if( indexByDefSchemaIdx != null ) {
			Map<CFBamChainPKey, ICFBamChainObj> dict;
			if( indexByDefSchemaIdx.containsKey( key ) ) {
				dict = indexByDefSchemaIdx.get( key );
				int len = dict.size();
				ICFBamChainObj arr[] = new ICFBamChainObj[len];
				Iterator<ICFBamChainObj> valIter = dict.values().iterator();
				int idx = 0;
				while( ( idx < len ) && valIter.hasNext() ) {
					arr[idx++] = valIter.next();
				}
				if( idx < len ) {
					throw new CFLibArgumentUnderflowException( getClass(),
						S_ProcName,
						0,
						"idx",
						idx,
						len );
				}
				else if( valIter.hasNext() ) {
					throw new CFLibArgumentOverflowException( getClass(),
							S_ProcName,
							0,
							"idx",
							idx,
							len );
				}
				for( idx = 0; idx < len; idx ++ ) {
					arrayList.add( arr[idx] );
				}
			}
		}
		else {
			ICFBamChainObj obj;
			Iterator<ICFBamChainObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getBuff().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<ICFBamChainObj> cmp = new Comparator<ICFBamChainObj>() {
			public int compare( ICFBamChainObj lhs, ICFBamChainObj rhs ) {
				if( lhs == null ) {
					if( rhs == null ) {
						return( 0 );
					}
					else {
						return( -1 );
					}
				}
				else if( rhs == null ) {
					return( 1 );
				}
				else {
					CFBamChainPKey lhsPKey = lhs.getPKey();
					CFBamChainPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	public ICFBamChainObj readCachedChainByUNameIdx( long TenantId,
		long TableId,
		String Name )
	{
		ICFBamChainObj obj = null;
		CFBamChainByUNameIdxKey key = ((ICFBamSchema)schema.getBackingStore()).getFactoryChain().newUNameIdxKey();
		key.setRequiredTenantId( TenantId );
		key.setRequiredTableId( TableId );
		key.setRequiredName( Name );
		if( indexByUNameIdx != null ) {
			if( indexByUNameIdx.containsKey( key ) ) {
				obj = indexByUNameIdx.get( key );
			}
			else {
				Iterator<ICFBamChainObj> valIter = members.values().iterator();
				while( ( obj == null ) && valIter.hasNext() ) {
					obj = valIter.next();
					if( obj != null ) {
						if( obj.getBuff().compareTo( key ) != 0 ) {
							obj = null;
						}
					}
				}
			}
		}
		else {
			Iterator<ICFBamChainObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getBuff().compareTo( key ) != 0 ) {
						obj = null;
					}
				}
			}
		}
		return( obj );
	}

	public List<ICFBamChainObj> readCachedChainByPrevRelIdx( long PrevRelationTenantId,
		long PrevRelationId )
	{
		final String S_ProcName = "readCachedChainByPrevRelIdx";
		CFBamChainByPrevRelIdxKey key = ((ICFBamSchema)schema.getBackingStore()).getFactoryChain().newPrevRelIdxKey();
		key.setRequiredPrevRelationTenantId( PrevRelationTenantId );
		key.setRequiredPrevRelationId( PrevRelationId );
		ArrayList<ICFBamChainObj> arrayList = new ArrayList<ICFBamChainObj>();
		if( indexByPrevRelIdx != null ) {
			Map<CFBamChainPKey, ICFBamChainObj> dict;
			if( indexByPrevRelIdx.containsKey( key ) ) {
				dict = indexByPrevRelIdx.get( key );
				int len = dict.size();
				ICFBamChainObj arr[] = new ICFBamChainObj[len];
				Iterator<ICFBamChainObj> valIter = dict.values().iterator();
				int idx = 0;
				while( ( idx < len ) && valIter.hasNext() ) {
					arr[idx++] = valIter.next();
				}
				if( idx < len ) {
					throw new CFLibArgumentUnderflowException( getClass(),
						S_ProcName,
						0,
						"idx",
						idx,
						len );
				}
				else if( valIter.hasNext() ) {
					throw new CFLibArgumentOverflowException( getClass(),
							S_ProcName,
							0,
							"idx",
							idx,
							len );
				}
				for( idx = 0; idx < len; idx ++ ) {
					arrayList.add( arr[idx] );
				}
			}
		}
		else {
			ICFBamChainObj obj;
			Iterator<ICFBamChainObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getBuff().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<ICFBamChainObj> cmp = new Comparator<ICFBamChainObj>() {
			public int compare( ICFBamChainObj lhs, ICFBamChainObj rhs ) {
				if( lhs == null ) {
					if( rhs == null ) {
						return( 0 );
					}
					else {
						return( -1 );
					}
				}
				else if( rhs == null ) {
					return( 1 );
				}
				else {
					CFBamChainPKey lhsPKey = lhs.getPKey();
					CFBamChainPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	public List<ICFBamChainObj> readCachedChainByNextRelIdx( long NextRelationTenantId,
		long NextRelationId )
	{
		final String S_ProcName = "readCachedChainByNextRelIdx";
		CFBamChainByNextRelIdxKey key = ((ICFBamSchema)schema.getBackingStore()).getFactoryChain().newNextRelIdxKey();
		key.setRequiredNextRelationTenantId( NextRelationTenantId );
		key.setRequiredNextRelationId( NextRelationId );
		ArrayList<ICFBamChainObj> arrayList = new ArrayList<ICFBamChainObj>();
		if( indexByNextRelIdx != null ) {
			Map<CFBamChainPKey, ICFBamChainObj> dict;
			if( indexByNextRelIdx.containsKey( key ) ) {
				dict = indexByNextRelIdx.get( key );
				int len = dict.size();
				ICFBamChainObj arr[] = new ICFBamChainObj[len];
				Iterator<ICFBamChainObj> valIter = dict.values().iterator();
				int idx = 0;
				while( ( idx < len ) && valIter.hasNext() ) {
					arr[idx++] = valIter.next();
				}
				if( idx < len ) {
					throw new CFLibArgumentUnderflowException( getClass(),
						S_ProcName,
						0,
						"idx",
						idx,
						len );
				}
				else if( valIter.hasNext() ) {
					throw new CFLibArgumentOverflowException( getClass(),
							S_ProcName,
							0,
							"idx",
							idx,
							len );
				}
				for( idx = 0; idx < len; idx ++ ) {
					arrayList.add( arr[idx] );
				}
			}
		}
		else {
			ICFBamChainObj obj;
			Iterator<ICFBamChainObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getBuff().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<ICFBamChainObj> cmp = new Comparator<ICFBamChainObj>() {
			public int compare( ICFBamChainObj lhs, ICFBamChainObj rhs ) {
				if( lhs == null ) {
					if( rhs == null ) {
						return( 0 );
					}
					else {
						return( -1 );
					}
				}
				else if( rhs == null ) {
					return( 1 );
				}
				else {
					CFBamChainPKey lhsPKey = lhs.getPKey();
					CFBamChainPKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	public void deepDisposeChainByIdIdx( long TenantId,
		long Id )
	{
		ICFBamChainObj obj = readCachedChainByIdIdx( TenantId,
				Id );
		if( obj != null ) {
			obj.forget();
		}
	}

	public void deepDisposeChainByTenantIdx( long TenantId )
	{
		final String S_ProcName = "deepDisposeChainByTenantIdx";
		ICFBamChainObj obj;
		List<ICFBamChainObj> arrayList = readCachedChainByTenantIdx( TenantId );
		if( arrayList != null )  {
			Iterator<ICFBamChainObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	public void deepDisposeChainByChainTableIdx( long TenantId,
		long TableId )
	{
		final String S_ProcName = "deepDisposeChainByChainTableIdx";
		ICFBamChainObj obj;
		List<ICFBamChainObj> arrayList = readCachedChainByChainTableIdx( TenantId,
				TableId );
		if( arrayList != null )  {
			Iterator<ICFBamChainObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	public void deepDisposeChainByDefSchemaIdx( Long DefSchemaTenantId,
		Long DefSchemaId )
	{
		final String S_ProcName = "deepDisposeChainByDefSchemaIdx";
		ICFBamChainObj obj;
		List<ICFBamChainObj> arrayList = readCachedChainByDefSchemaIdx( DefSchemaTenantId,
				DefSchemaId );
		if( arrayList != null )  {
			Iterator<ICFBamChainObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	public void deepDisposeChainByUNameIdx( long TenantId,
		long TableId,
		String Name )
	{
		ICFBamChainObj obj = readCachedChainByUNameIdx( TenantId,
				TableId,
				Name );
		if( obj != null ) {
			obj.forget();
		}
	}

	public void deepDisposeChainByPrevRelIdx( long PrevRelationTenantId,
		long PrevRelationId )
	{
		final String S_ProcName = "deepDisposeChainByPrevRelIdx";
		ICFBamChainObj obj;
		List<ICFBamChainObj> arrayList = readCachedChainByPrevRelIdx( PrevRelationTenantId,
				PrevRelationId );
		if( arrayList != null )  {
			Iterator<ICFBamChainObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	public void deepDisposeChainByNextRelIdx( long NextRelationTenantId,
		long NextRelationId )
	{
		final String S_ProcName = "deepDisposeChainByNextRelIdx";
		ICFBamChainObj obj;
		List<ICFBamChainObj> arrayList = readCachedChainByNextRelIdx( NextRelationTenantId,
				NextRelationId );
		if( arrayList != null )  {
			Iterator<ICFBamChainObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	public ICFBamChainObj updateChain( ICFBamChainObj Obj ) {
		ICFBamChainObj obj = Obj;
		((ICFBamSchema)schema.getBackingStore()).getTableChain().updateChain( schema.getAuthorization(),
			Obj.getChainBuff() );
		obj = (ICFBamChainObj)Obj.realise();
		obj.endEdit();
		return( obj );
	}

	public void deleteChain( ICFBamChainObj Obj ) {
		ICFBamChainObj obj = Obj;
		((ICFBamSchema)schema.getBackingStore()).getTableChain().deleteChain( schema.getAuthorization(),
			obj.getChainBuff() );
		Obj.forget();
	}

	public void deleteChainByIdIdx( long TenantId,
		long Id )
	{
		CFBamChainPKey pkey = ((ICFBamSchema)schema.getBackingStore()).getFactoryChain().newPKey();
		pkey.setRequiredTenantId( TenantId );
		pkey.setRequiredId( Id );
		ICFBamChainObj obj = readChain( pkey );
		if( obj != null ) {
			ICFBamChainEditObj editObj = (ICFBamChainEditObj)obj.getEdit();
			boolean editStarted;
			if( editObj == null ) {
				editObj = (ICFBamChainEditObj)obj.beginEdit();
				if( editObj != null ) {
					editStarted = true;
				}
				else {
					editStarted = false;
				}
			}
			else {
				editStarted = false;
			}
			if( editObj != null ) {
				editObj.deleteInstance();
				if( editStarted ) {
					editObj.endEdit();
				}
			}
			obj.forget();
		}
		deepDisposeChainByIdIdx( TenantId,
				Id );
	}

	public void deleteChainByTenantIdx( long TenantId )
	{
		CFBamChainByTenantIdxKey key = ((ICFBamSchema)schema.getBackingStore()).getFactoryChain().newTenantIdxKey();
		key.setRequiredTenantId( TenantId );
		if( indexByTenantIdx == null ) {
			indexByTenantIdx = new HashMap< CFBamChainByTenantIdxKey,
				Map< CFBamChainPKey, ICFBamChainObj > >();
		}
		if( indexByTenantIdx.containsKey( key ) ) {
			Map<CFBamChainPKey, ICFBamChainObj> dict = indexByTenantIdx.get( key );
			((ICFBamSchema)schema.getBackingStore()).getTableChain().deleteChainByTenantIdx( schema.getAuthorization(),
				TenantId );
			Iterator<ICFBamChainObj> iter = dict.values().iterator();
			ICFBamChainObj obj;
			List<ICFBamChainObj> toForget = new LinkedList<ICFBamChainObj>();
			while( iter.hasNext() ) {
				obj = iter.next();
				toForget.add( obj );
			}
			iter = toForget.iterator();
			while( iter.hasNext() ) {
				obj = iter.next();
				obj.forget();
			}
			indexByTenantIdx.remove( key );
		}
		else {
			((ICFBamSchema)schema.getBackingStore()).getTableChain().deleteChainByTenantIdx( schema.getAuthorization(),
				TenantId );
		}
		deepDisposeChainByTenantIdx( TenantId );
	}

	public void deleteChainByChainTableIdx( long TenantId,
		long TableId )
	{
		CFBamChainByChainTableIdxKey key = ((ICFBamSchema)schema.getBackingStore()).getFactoryChain().newChainTableIdxKey();
		key.setRequiredTenantId( TenantId );
		key.setRequiredTableId( TableId );
		if( indexByChainTableIdx == null ) {
			indexByChainTableIdx = new HashMap< CFBamChainByChainTableIdxKey,
				Map< CFBamChainPKey, ICFBamChainObj > >();
		}
		if( indexByChainTableIdx.containsKey( key ) ) {
			Map<CFBamChainPKey, ICFBamChainObj> dict = indexByChainTableIdx.get( key );
			((ICFBamSchema)schema.getBackingStore()).getTableChain().deleteChainByChainTableIdx( schema.getAuthorization(),
				TenantId,
				TableId );
			Iterator<ICFBamChainObj> iter = dict.values().iterator();
			ICFBamChainObj obj;
			List<ICFBamChainObj> toForget = new LinkedList<ICFBamChainObj>();
			while( iter.hasNext() ) {
				obj = iter.next();
				toForget.add( obj );
			}
			iter = toForget.iterator();
			while( iter.hasNext() ) {
				obj = iter.next();
				obj.forget();
			}
			indexByChainTableIdx.remove( key );
		}
		else {
			((ICFBamSchema)schema.getBackingStore()).getTableChain().deleteChainByChainTableIdx( schema.getAuthorization(),
				TenantId,
				TableId );
		}
		deepDisposeChainByChainTableIdx( TenantId,
				TableId );
	}

	public void deleteChainByDefSchemaIdx( Long DefSchemaTenantId,
		Long DefSchemaId )
	{
		CFBamChainByDefSchemaIdxKey key = ((ICFBamSchema)schema.getBackingStore()).getFactoryChain().newDefSchemaIdxKey();
		key.setOptionalDefSchemaTenantId( DefSchemaTenantId );
		key.setOptionalDefSchemaId( DefSchemaId );
		if( indexByDefSchemaIdx == null ) {
			indexByDefSchemaIdx = new HashMap< CFBamChainByDefSchemaIdxKey,
				Map< CFBamChainPKey, ICFBamChainObj > >();
		}
		if( indexByDefSchemaIdx.containsKey( key ) ) {
			Map<CFBamChainPKey, ICFBamChainObj> dict = indexByDefSchemaIdx.get( key );
			((ICFBamSchema)schema.getBackingStore()).getTableChain().deleteChainByDefSchemaIdx( schema.getAuthorization(),
				DefSchemaTenantId,
				DefSchemaId );
			Iterator<ICFBamChainObj> iter = dict.values().iterator();
			ICFBamChainObj obj;
			List<ICFBamChainObj> toForget = new LinkedList<ICFBamChainObj>();
			while( iter.hasNext() ) {
				obj = iter.next();
				toForget.add( obj );
			}
			iter = toForget.iterator();
			while( iter.hasNext() ) {
				obj = iter.next();
				obj.forget();
			}
			indexByDefSchemaIdx.remove( key );
		}
		else {
			((ICFBamSchema)schema.getBackingStore()).getTableChain().deleteChainByDefSchemaIdx( schema.getAuthorization(),
				DefSchemaTenantId,
				DefSchemaId );
		}
		deepDisposeChainByDefSchemaIdx( DefSchemaTenantId,
				DefSchemaId );
	}

	public void deleteChainByUNameIdx( long TenantId,
		long TableId,
		String Name )
	{
		if( indexByUNameIdx == null ) {
			indexByUNameIdx = new HashMap< CFBamChainByUNameIdxKey,
				ICFBamChainObj >();
		}
		CFBamChainByUNameIdxKey key = ((ICFBamSchema)schema.getBackingStore()).getFactoryChain().newUNameIdxKey();
		key.setRequiredTenantId( TenantId );
		key.setRequiredTableId( TableId );
		key.setRequiredName( Name );
		ICFBamChainObj obj = null;
		if( indexByUNameIdx.containsKey( key ) ) {
			obj = indexByUNameIdx.get( key );
			((ICFBamSchema)schema.getBackingStore()).getTableChain().deleteChainByUNameIdx( schema.getAuthorization(),
				TenantId,
				TableId,
				Name );
			obj.forget();
		}
		else {
			((ICFBamSchema)schema.getBackingStore()).getTableChain().deleteChainByUNameIdx( schema.getAuthorization(),
				TenantId,
				TableId,
				Name );
		}
		deepDisposeChainByUNameIdx( TenantId,
				TableId,
				Name );
	}

	public void deleteChainByPrevRelIdx( long PrevRelationTenantId,
		long PrevRelationId )
	{
		CFBamChainByPrevRelIdxKey key = ((ICFBamSchema)schema.getBackingStore()).getFactoryChain().newPrevRelIdxKey();
		key.setRequiredPrevRelationTenantId( PrevRelationTenantId );
		key.setRequiredPrevRelationId( PrevRelationId );
		if( indexByPrevRelIdx == null ) {
			indexByPrevRelIdx = new HashMap< CFBamChainByPrevRelIdxKey,
				Map< CFBamChainPKey, ICFBamChainObj > >();
		}
		if( indexByPrevRelIdx.containsKey( key ) ) {
			Map<CFBamChainPKey, ICFBamChainObj> dict = indexByPrevRelIdx.get( key );
			((ICFBamSchema)schema.getBackingStore()).getTableChain().deleteChainByPrevRelIdx( schema.getAuthorization(),
				PrevRelationTenantId,
				PrevRelationId );
			Iterator<ICFBamChainObj> iter = dict.values().iterator();
			ICFBamChainObj obj;
			List<ICFBamChainObj> toForget = new LinkedList<ICFBamChainObj>();
			while( iter.hasNext() ) {
				obj = iter.next();
				toForget.add( obj );
			}
			iter = toForget.iterator();
			while( iter.hasNext() ) {
				obj = iter.next();
				obj.forget();
			}
			indexByPrevRelIdx.remove( key );
		}
		else {
			((ICFBamSchema)schema.getBackingStore()).getTableChain().deleteChainByPrevRelIdx( schema.getAuthorization(),
				PrevRelationTenantId,
				PrevRelationId );
		}
		deepDisposeChainByPrevRelIdx( PrevRelationTenantId,
				PrevRelationId );
	}

	public void deleteChainByNextRelIdx( long NextRelationTenantId,
		long NextRelationId )
	{
		CFBamChainByNextRelIdxKey key = ((ICFBamSchema)schema.getBackingStore()).getFactoryChain().newNextRelIdxKey();
		key.setRequiredNextRelationTenantId( NextRelationTenantId );
		key.setRequiredNextRelationId( NextRelationId );
		if( indexByNextRelIdx == null ) {
			indexByNextRelIdx = new HashMap< CFBamChainByNextRelIdxKey,
				Map< CFBamChainPKey, ICFBamChainObj > >();
		}
		if( indexByNextRelIdx.containsKey( key ) ) {
			Map<CFBamChainPKey, ICFBamChainObj> dict = indexByNextRelIdx.get( key );
			((ICFBamSchema)schema.getBackingStore()).getTableChain().deleteChainByNextRelIdx( schema.getAuthorization(),
				NextRelationTenantId,
				NextRelationId );
			Iterator<ICFBamChainObj> iter = dict.values().iterator();
			ICFBamChainObj obj;
			List<ICFBamChainObj> toForget = new LinkedList<ICFBamChainObj>();
			while( iter.hasNext() ) {
				obj = iter.next();
				toForget.add( obj );
			}
			iter = toForget.iterator();
			while( iter.hasNext() ) {
				obj = iter.next();
				obj.forget();
			}
			indexByNextRelIdx.remove( key );
		}
		else {
			((ICFBamSchema)schema.getBackingStore()).getTableChain().deleteChainByNextRelIdx( schema.getAuthorization(),
				NextRelationTenantId,
				NextRelationId );
		}
		deepDisposeChainByNextRelIdx( NextRelationTenantId,
				NextRelationId );
	}
}
